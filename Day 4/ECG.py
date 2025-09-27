#!/usr/bin/env python3
import time
import threading
import math
import random
import matplotlib.pyplot as plt
import matplotlib.animation as animation
import sys

stop_flag = False   # switch to flatline
exit_flag = False   # switch to program exit

def ecg_waveform(t):
    return 0.8 * math.sin(2 * math.pi * 1.3 * t) * math.exp(-0.1 * (t % 1.0)) + 0.05 * random.random()

def plotter():
    global exit_flag
    fig, ax = plt.subplots()
    xs, ys = [], []
    line, = ax.plot([], [], lw=2)
    ax.set_ylim(-1.5, 1.5)
    ax.set_xlim(0, 10)
    ax.set_title("ECG Simulation")
    ax.set_xlabel("Time (s)")
    ax.set_ylabel("Amplitude")

    start = time.time()

    def update(frame):
        global stop_flag, exit_flag
        t = time.time() - start

        if stop_flag:
            xs.append(t)
            ys.append(0.0)  # flatline
        else:
            xs.append(t)
            ys.append(ecg_waveform(t))

        if len(xs) > 200:
            xs.pop(0)
            ys.pop(0)

        line.set_data(xs, ys)
        ax.set_xlim(max(0, xs[-1] - 10), xs[-1])

        if exit_flag:
            plt.close(fig)  # close plot window after 70 sec

        return line,

    ani = animation.FuncAnimation(fig, update, interval=100, blit=True)
    plt.show()

def monitor():
    global stop_flag, exit_flag
    print("ECG Monitor with Graph")
    print("Rules:")
    print("1. Runs 60 seconds, then flatline for 10 seconds.")
    print("2. ECG waveform displayed in graph window.")
    print("3. After flatline, program exits.")
    print()

    start = time.time()
    while True:
        elapsed = int(time.time() - start)
        mins = elapsed // 60
        secs = elapsed % 60

        if elapsed < 60:
            hr = 70 + random.randint(-3, 3)
            if secs % 10 == 0:
                print(f"Time: {mins:02d}:{secs:02d} | HR: {hr} bpm")

        elif elapsed == 60:
            print(f"Time: {mins:02d}:{secs:02d} | ALERT: Patient flatlined!")
            stop_flag = True

        elif elapsed >= 70:
            print(f"Time: {mins:02d}:{secs:02d} | Program exiting...")
            exit_flag = True
            break

        time.sleep(1)

def main():
    t1 = threading.Thread(target=monitor)
    t2 = threading.Thread(target=plotter)
    t1.start()
    t2.start()
    t1.join()
    t2.join()
    sys.exit(0)

if __name__ == "__main__":
    main()