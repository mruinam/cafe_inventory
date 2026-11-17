What did you predict for Warmup.java, and what did it actually print? Explain the lines that surprised you.

Predicted output 

7 5 127
Two 
Three

Actual output

"C:\Program Files\Java\jdk-27.0.1.0.3\bin\java.exe" "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA 2026.3\plugins\java\lib\idea_rt.jar=59454" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath E:\Mrunali\AirTribe\cafe_inventory\out\production\cafe_inventory Warmup
7 5.0 -126
Two
Three


What is the difference between the static variable totalProducts and the instance variable name?

Static variable totalProducts is a common copy which can be shared in all the objects of the class. If update is done on variable by any object it will be reflected to all the other objects as well.
Instances variable is different for all the objects and the scope is inside the object itself gets initialized in the objects.

What does the copy constructor do, and why does changing p2.name not change p1.name?
Copy constructor uses the object passed as the parameter as the argument and creates the new object 
P2.name will not change the P1.name as these are two different object and the name variable is different for both the objects. 

Why does Java force you to write (int) average when converting a double to an int, and what happens to the decimal part?

We write (int) to typecast the data type of double to int, the decimal part of the number gets discarded 

