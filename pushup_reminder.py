#!/usr/bin/env python3
"""
Pushup Reminder with Notifications and System Startup
Reminds you to do pushups every 30 minutes with visual and audio alerts.
"""

import threading
import time
import sys
import platform
from datetime import datetime


class PushupReminder:
    def __init__(self, interval_minutes=30):
        """
        Initialize the pushup reminder.
        
        Args:
            interval_minutes: Interval in minutes between reminders (default 30)
        """
        self.interval_minutes = interval_minutes
        self.interval_seconds = interval_minutes * 60
        self.running = False
        self.last_reminder_time = None
        
    def play_sound(self):
        """Play a reminder sound."""
        try:
            # Try different sound files based on platform
            sound_path = self._get_sound_file()
            
            if sound_path and platform.system() == "Linux":
                import subprocess
                subprocess.run(["paplay", sound_path])
            elif platform.system() == "Darwin":  # macOS
                import subprocess
                subprocess.run(["afplay", sound_path])
            elif platform.system() == "Windows":
                import winsound
                winsound.Beep(frequency=1000, duration=200)  # Simple beep
                
        except Exception as e:
            print(f"Sound playback failed: {e}")
    
    def _get_sound_file(self):
        """Get an appropriate sound file path."""
        try:
            import os
            
            # Check if a sound file exists in the same directory
            script_dir = os.path.dirname(os.path.abspath(__file__))
            sound_files = [
                "notification.mp3",
                "alert.wav",
                "remind.ogg"
            ]
            
            for sound_file in sound_files:
                sound_path = os.path.join(script_dir, sound_file)
                if os.path.exists(sound_path):
                    return sound_path
            
            # Return a default online sound URL (for systems that support it)
            return None
            
        except Exception:
            return None
    
    def show_popup(self, message):
        """Display a popup notification."""
        try:
            if platform.system() == "Darwin":  # macOS
                import subprocess
                subprocess.run(["osascript", "-e", f'display notification "{message}" with title "Pushup Reminder"'])
            
            elif platform.system() == "Linux":
                import subprocess
                
                # Try different notification systems
                try:
                    subprocess.run(["notify-send", "-u critical", "-t 10000", "-i", "fitness", message])
                except FileNotFoundError:
                    # Fallback to terminal print if notify-send not available
                    pass
            
            elif platform.system() == "Windows":
                import ctypes
                
                # Use Win32 API for popup
                class ShellAPI(ctypes.Structure):
                    _fields_ = [
                        ("hWnd", ctypes.c_void_p),
                        ("lpszText", ctypes.c_wchar_p),
                        ("uType", ctypes.c_uint)
                    ]
                
                # Create a simple message box (less intrusive than critical)
                ctypes.windll.user32.MessageBoxW(
                    0, 
                    f"🔔 PUSHUP REMINDER!\n\n{message}", 
                    "Time for Pushups!", 
                    0x40
                )
                
        except Exception as e:
            # Fallback to print
            self._print_notification(message)
    
    def _print_notification(self, message):
        """Print notification to console (fallback method)."""
        timestamp = datetime.now().strftime("%H:%M:%S")
        
        # Create a clear visual indicator with ANSI codes for better visibility
        ansi_reset = "\033[0m"
        ansi_yellow = "\033[93m"
        ansi_blue = "\033[96m"
        ansi_red = "\033[91m"
        
        print(f"{ansi_red}{'='*50}{ansi_reset}")
        print(f"{ansi_yellow}🔔 PUSHUP REMINDER ALERT!{ansi_reset}")
        print(f"{ansi_blue}⏰ Time: {timestamp}{ansi_reset}")
        print(f"{ansi_yellow}💪 {message}{ansi_reset}")
        print(f"{ansi_red}{'='*50}{ansi_reset}\n")
    
    def send_notification(self, message):
        """Send a comprehensive notification (sound + popup)."""
        
        # First try to play sound
        sound_path = self._get_sound_file()
        if sound_path:
            try:
                import subprocess
                if platform.system() == "Linux":
                    subprocess.run(["paplay", sound_path], check=False)
                elif platform.system() == "Darwin":
                    subprocess.run(["afplay", sound_path], check=False)
            except Exception:
                pass
        
        # Then show popup/notification
        self.show_popup(message)
    
    def start_timer(self):
        """Start the pushup reminder timer."""
        self.running = True
        
        while self.running:
            current_time = time.time()
            
            if self.last_reminder_time is None or (current_time - self.last_reminder_time) >= self.interval_seconds:
                current_time_formatted = datetime.now().strftime("%H:%M:%S")
                
                # Cycle through different messages
                messages = [
                    "🔥 Time for Pushups!",
                    "💪 Let's work out your upper body!",
                    "⏰ Don't forget your 30-minute pushup session!",
                    "🏋️‍♂️ Perfect time for some strength training!",
                    "🎯 Stay active - do your pushups now!",
                ]
                
                selected_message = messages[len(messages) % len(messages)]
                
                self.send_notification(selected_message)
                
                self.last_reminder_time = current_time
                
                # Print to console as well (for debugging or headless systems)
                print(f"\n[Debug] Reminder triggered at: {current_time_formatted}")
            
            sleep_interval = 5 if self.running else 1
            time.sleep(sleep_interval)
    
    def stop_timer(self):
        """Stop the pushup reminder timer."""
        self.running = False
        print("\n⏹️ Pushup reminder stopped.")


def create_startup_script():
    """Create appropriate startup script for the current platform."""
    
    if platform.system() == "Linux":
        return create_linux_startup_script()
    elif platform.system() == "Darwin":
        return create_macos_startup_script()
    elif platform.system() == "Windows":
        return create_windows_startup_script()
    else:
        return None


def create_linux_startup_script():
    """Create startup script for Linux."""
    script_content = '''#!/bin/bash
# Pushup Reminder Startup Script for Linux

SCRIPT_PATH="/path/to/your/pushup_reminder.py"  # Update this path
USER="$USER"

# Add to user crontab (runs every time you login)
echo "*/5 * * * * /usr/bin/python3 $SCRIPT_PATH" | crontab -

# OR, create a systemd service
cat > /etc/systemd/system/pushup-reminder.service << EOF
[Unit]
Description=Pushup Reminder Service
After=network.target

[Service]
Type=simple
ExecStart=/usr/bin/python3 /path/to/your/pushup_reminder.py
Restart=always
User=$USER
WorkingDirectory=/path/to/script/directory

[Install]
WantedBy=multi-user.target
EOF

# Enable and start the service:
# sudo systemctl daemon-reload
# sudo systemctl enable pushup-reminder.service
# sudo systemctl start pushup-reminder.service
'''
    return script_content


def create_macos_startup_script():
    """Create startup script for macOS."""
    script_content = '''#!/bin/bash
# Pushup Reminder Startup Script for macOS

SCRIPT_PATH="/path/to/your/pushup_reminder.py"  # Update this path
USER="$USER"

# Option 1: Add to login items (GUI method)
# 1. Find the file location: "/Applications/Utilities/System Events.app" equivalent
# 2. File > Export... and save .plist file for login items
# 3. Or use LaunchAgents

# Create launch agent
cat > ~/Library/LaunchAgents/pushup-reminder.plist << EOF
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0">
<dict>
    <key>Label</key>
    <string>pushup-reminder</string>
    <key>ProgramArguments</key>
    <array>
        <string>/usr/bin/python3</string>
        <string>/path/to/your/pushup_reminder.py</string>
    </array>
    <key>WorkingDirectory</key>
    <string>/path/to/script/directory</string>
    <key>RunAtLoad</key>
    <true/>
    <key>Nice</key>
    <integer>-1</integer>
    <key>StartInterval</key>
    <integer>3600</integer>  <!-- Check every hour -->
</dict>
</plist>
EOF

# Install the launch agent:
# cp ~/Library/LaunchAgents/pushup-reminder.plist /Library/LaunchAgents/
# launchctl load -w ~/Library/LaunchAgents/pushup-reminder.plist

# Option 2: Simply add to login items via GUI
# Open System Preferences > Users & Groups > [Your User] > Login Items
# Add the script (.py file) here, or create an .app bundle
'''
    return script_content


def create_windows_startup_script():
    """Create startup script for Windows."""
    script_content = '''@echo off
REM Pushup Reminder Startup Script for Windows

REM Set the path to your Python script (update this!)
SET SCRIPT_PATH=C:\\path\\to\\your\\pushup_reminder.py

REM Method 1: Add to Windows Task Scheduler
REM 1. Press Win + R, type "taskschd.msc"
REM 2. Click "Create Task..." in the Actions panel
REM 3. Configure:
REM    - General tab: Name "Pushup Reminder", Run with highest privileges
REM    - Triggers tab: New, Begin: log on or start Windows
REM    - Conditions: Start when available on DC network
REM    - Actions tab: Start a program = python.exe, arguments = script path

REM Method 2: Add to startup folder (simpler)
START "" "C:\\Users\\YourUsername\\AppData\\Roaming\\Microsoft\\Windows\\Start Menu\\Programs\\Startup\\pushup_reminder.py"

REM For Python scripts to run from startup folder, create an .bat wrapper:
cat > "%TEMP%\\pushup_reminder.bat" << EOF
@echo off
python "$(cd /d "%~dp0")pushup_reminder.py"
EOF

'''
    return script_content


def main():
    """Main function to run the pushup reminder."""
    print("=" * 60)
    print("🧘‍♂️ PUSHUP REMINDER SYSTEM")
    print("=" * 60)
    
    # Get current platform
    system = platform.system()
    print(f"\nPlatform: {system}")
    
    try:
        # Create and start the reminder
        reminder = PushupReminder(interval_minutes=30)
        
        print("\n✅ Pushup reminder started!")
        print(f"📅 You will be reminded every {reminder.interval_minutes} minutes.")
        print("💡 Press Ctrl+C to stop the timer.\n")
        
        # Display startup instructions for your platform
        print("=" * 60)
        print("🚀 TO RUN AT SYSTEM STARTUP:")
        print("=" * 60)
        print(f"\nPlatform: {system}")
        print("\nInstructions:")
        
        if system == "Linux":
            print("\nFor Linux (choose one):")
            print("  1. Add script to crontab:")
            print("     Edit crontab: crontab -e")
            print("     Add line: */5 * * * * python3 /full/path/to/pushup_reminder.py")
            print("\n  2. Create systemd service (recommended for production):")
            print("     Run the included pushup_reminder.service file with sudo")
            print("     Then run:")
            print("       sudo systemctl daemon-reload")
            print("       sudo systemctl enable pushup-reminder.service")
            print("       sudo systemctl start pushup-reminder.service")
        
        elif system == "Darwin":
            print("\nFor macOS:")
            print("  Method 1: Copy the included pushup_reminder.plist to your Login Items")
            print("  Method 2: System Preferences > Users & Groups > Login Items > Add script")
            print("  Method 3: Use the create_startup_script() function below")
            
        elif system == "Windows":
            print("\nFor Windows:")
            print("  1. Press Win + R, type 'taskschd.msc' and press Enter")
            print("  2. Create a new task in Task Scheduler")
            print("  3. Set trigger to start when user logs on or system starts")
            print("  4. Action: python.exe -f full\\path\\to\\pushup_reminder.py")
        
        try:
            # Start the timer in a separate thread
            timer_thread = threading.Thread(target=reminder.start_timer)
            timer_thread.daemon = True
            timer_thread.start()
            
            # Wait indefinitely until interrupted
            while reminder.running:
                time.sleep(1)
                
        except KeyboardInterrupt:
            print("\n\n⚠️ Stopping pushup reminder...")
            reminder.stop_timer()
            
    except Exception as e:
        print(f"\n❌ Error occurred: {e}")


if __name__ == "__main__":
    main()
