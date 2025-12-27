# Process Scheduler Simulator

A Java-based graphical simulator that demonstrates various process scheduling algorithms in operating systems.

## Features

- Multiple scheduling algorithms:
  - First In First Out (FIFO)
  - Shortest Job Next (SJN) 
  - Round Robin (RR)
  - Shortest Remaining Time (SRT)
- Process state transitions:
  - Ready
  - Running (Execution)
  - Blocked
  - Suspended Ready
  - Suspended Blocked
- Interactive GUI with real-time visualization
- Manual and random process generation
- Process timer with pause/resume functionality

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Java Swing library (included in JDK)

### Running the Application

1. Compile the Java file:
```bash
javac Simulador.java
```

2. Run the compiled program:
```bash
java Simulador
```

## Usage

1. Add processes either manually or randomly:
   - Manual: Enter process name and execution time
   - Random: Generate multiple processes with random execution times

2. Select a scheduling algorithm:
   - FIFO: First come first served execution
   - SJN: Shortest job is executed first
   - RR: Round Robin (requires quantum value)
   - SRT: Shortest remaining time first

3. Use the interface buttons to:
   - Move processes between states
   - Pause/Resume process execution
   - Monitor process execution time

## Project Structure

- `Simulador.java`: Main application file containing the GUI and scheduling logic
- `README.md`: Project documentation

## Author

- Fernando (GitHub: ferba)