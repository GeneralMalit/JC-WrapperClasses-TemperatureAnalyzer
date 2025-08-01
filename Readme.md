# Laboratory Activity: Daily Temperature Tracker & Analyzer
## General Malit

Sample Outputs

![image.png](image.png)
![image2.png](image2.png)

### Analysis:

The primary objective was to reinforce the knowledge of what wrapper classes are, why they exist and how to manipulate them.
We start with taking input (which is always read as a String) and convert it into a numerical primitive type (double) so that mathematical operations may be performed on it.
Error handling also exists to drill in the best practice of handling invalid user input.

The next part of wrapping object creation taught how to "box" a primitive value to its wrapper object. This is essential when we need to treat the primitive as an object, for instance, when using methods available only on objects, or when working with Java collections (which stores only objects and not primitives)

Part 3 highlighted how to compare two wrapper objects. It demonstrated that compareTo() provides a more structured way to compare objects rather than simply using == (which would compare object references, and not values of the non-primitive types) or <, > operators (they work on primitives but not typically on objects without unboxing). Being able to understand its return values is key for logical flow

The next part saw us convert the wrapper back to primitive using floatValue() and intValue(). This is called the "unboxing" process. The learning point here was observing the effect of converting a double to an int. This showed data truncation and the data loss that happens when downcasting numerical types.

The last part was integrating the idea with the third input, we needed another numerical comparison, but this time we are using Math.max() utility to find the larger of two numbers, and this shows that sometimes, converting back to primitives for certain operations (like Math.max) can be simpler.