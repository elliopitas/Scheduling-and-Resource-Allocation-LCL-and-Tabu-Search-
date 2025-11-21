# Description
The description of the project is located in [spec pdf](70068_1_spec.pdf)
# Running the project
This project was made using oracle openJDK 23.0.1
## Using inteliJ IDEA
The project was made using inteliJ IDEA, so it is recommended to use it to run the project.

### Setup
1. Open the project in inteliJ IDEA
2. Right-click on the src folder and click "Mark Directory as" > "Sources Root"
3. Set the project SDK to openJDK 23 when prompted
4. From the main menu click on "File" > "Project Structure" then "Project", then click on the "+" and  write "out" in the "Compiler output" field to output compiled files to "out" folder in root.
5. From the main menu click on "File" > "Project Structure" then "Libraries", then click on the "+" and select the lib directory located in the root.
### Running EX1
Open the LCL.java file located in the EX1 package and press the green play button located on the left of the ``main`` method.
### Running EX2
Open TabuSearch.java file located in the EX2 package and press the green play button located on the left of the ``main`` method.
### warning
Running it as described above might result in jetbrains giving an error about the output directory not being specified, to fix this, click "configure" on the error and write "out" in the "Compiler output" field. The menu can also be found from "File" > "Project Structure" then "Project".
Then the program should run without any issues, compiling the project into the out folder in the root.
## Running the project from command line
## Compiling
### Linux and macOS
```shell
javac -cp "./src/:./lib/*" -d ./out/ ./src/EX1/*.java ./src/EX2/*.java
```
### Windows
```shell
javac -cp ".\src\;.\lib\*" -d .\out\ .\src\EX1\*.java .\src\EX2\*.java
```
## Running
### Linux and macOS
#### EX1
```shell
java -cp "./out/:./lib/*" EX1/LCL
```
#### EX2
```shell
java -cp "./out/:./lib/*" EX2/TabuSearch
```
### Windows
#### EX1
```shell
java -cp ".\out\;.\lib\*" EX1/LCL
```
#### EX2
```shell
java -cp ".\out\;.\lib\*" EX2/TabuSearch
```
