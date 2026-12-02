"""Capturas y acciones del emulador para el laboratorio 14."""
import pathlib
import subprocess
import sys
import time

ADB = r"C:\Users\basti\AppData\Local\Android\Sdk\platform-tools\adb.exe"
ROOT = pathlib.Path(__file__).resolve().parent.parent
SHOTS = ROOT / "evidencias" / "emulador"
SHOTS.mkdir(parents=True, exist_ok=True)
VIDEOS = ROOT / "videos"
VIDEOS.mkdir(parents=True, exist_ok=True)
recording = None
recording_name = None


def adb(*args, **kwargs):
    return subprocess.run([ADB, "-s", "emulator-5554", *args], check=True, **kwargs)


for command in sys.argv[1:]:
    action, _, value = command.partition(":")
    if action == "shot":
        result = adb("exec-out", "screencap", "-p", stdout=subprocess.PIPE)
        (SHOTS / (value + ".png")).write_bytes(result.stdout)
        print("Captura:", value)
    elif action == "key":
        adb("shell", "input", "keyevent", value)
    elif action == "tap":
        adb("shell", "input", "tap", *value.split(","))
    elif action == "text":
        adb("shell", "input", "text", value.replace(" ", "%s"))
    elif action == "swipe":
        adb("shell", "input", "swipe", *value.split(","))
    elif action in ("down", "move", "up"):
        adb("shell", "input", "motionevent", action.upper(), *value.split(","))
    elif action == "wait":
        time.sleep(float(value))
    elif action == "start":
        adb("shell", "am", "start", "-n", value)
    elif action == "record":
        recording_name, seconds = value.split(",")
        recording = subprocess.Popen([ADB, "-s", "emulator-5554", "shell", "screenrecord", "--time-limit", seconds, "/sdcard/" + recording_name + ".mp4"])
        time.sleep(2)
    elif action == "finish":
        if recording is None:
            raise ValueError("No hay grabación activa")
        recording.wait(timeout=180)
        if recording.returncode:
            raise RuntimeError("Falló la grabación del emulador")
        adb("pull", "/sdcard/" + recording_name + ".mp4", str(VIDEOS / (recording_name + ".mp4")))
        print("Video:", recording_name)
    else:
        raise ValueError("Acción no reconocida: " + command)
