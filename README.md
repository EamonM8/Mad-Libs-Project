# Mad-Libs-Project
A fully playable construction of Mad Libs that can be played between two players, with additional features to make it relevant and useful.

The idea is the game is a Mad-Libs style game between two people, with each mad lib paragraph featuring 7 lines, with one blank "***" each. The game would first print out the first line of a random mad lib paragraph and prompt the user to enter something to fill in the blank. They enter something, and it saves that somewhere to print later. Then the terminal clears and the next person gets the next lines and does the same thing. Seven lines later, all 7 filled in lines of the mad lib paragraph are printed at the end and the project then rolls for another mad lib paragraph. 

Below is an example of two mad lib pragraphs and how they are seperated and formatted.

```
I woke up to a/an *** alarm clock ringing in my ear.
My *** were floating upside down by the ceiling.
I *** out the front door without putting on my shoes.
A giant pigeon chased me *** down the sidewalk.
I tripped over a runaway *** in the crosswalk.
"***!" I yelled as my coffee spilled everywhere.
Luckily, I made it to work on a *** just in time

I spilled hot coffee on my boss's *** shirt this morning.
Then I tried to *** across the room to hide.
My shoelace caught a *** and I slid into a filing cabinet.
Dozens of *** papers flew into the air like confetti.
The office cat stared at me and let out a loud ***.
My coworker offered me a *** banana to calm my nerves.
I promised to work from home for the next *** weeks.
```
Here is an example of a terminal:

```
I spilled hot coffee on my boss's *** shirt this morning.
Enter a word to fill in the blank:
[user input:] dog
[terminal cleared]
Then I tried to *** across the room to hide.
Enter a word to fill in the blank:
[user input:] fly
[and so on for the rest of the 7 lines]
[here is an example of a final output for one madlib]

I spilled hot coffee on my boss's dog shirt this morning.
Then I tried to fly across the room to hide.
My shoelace caught a cat and I slid into a filing cabinet.
Dozens of weird papers flew into the air like confetti.
The office cat stared at me and let out a loud ow.
My coworker offered me a silly banana to calm my nerves.
I promised to work from home for the next seven weeks.

[And then a new madlib line is pasted for round 2].
``