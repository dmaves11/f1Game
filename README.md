# Formula 1 Track Game
### Description
#### I am a big Formula 1 fan, but I am also new to the sport. I wanted to created a little quiz to help me learn the tracks that have been raced on. This quiz includes both current and past tracks that have been on the racing calendar. The quiz will display an image of a track outline, along with four options for the user to select. When the right answer is clicked, a point is added to the score, and the next question is shown. When the incorrect answer is selected, the user loses one of their lives and the user is told to try again. If the user loses all their lives, they are brought to a screen saying they lost, and given the option to play again. If the user goes through all the questions correctly, they are brought to a screen saying they won, and given the option to play again.
---
### Components
#### - Built with Java and JavaFX
#### - Uses buttons, labels, HBoxes, and VBoxes for the displays
#### - Uses if & if else statements to update the graphics when buttons are selected
#### - For loops to create buttons for each option in the multiple choice array
#### - Added visibility properties to turn on and off the display for buttons and labels
---
### UML Class Diagram
#### There is a question class that includes the image file, correct answer, and an array for the multiple choice options. Each question added has their own unique image file, correct answer, and multiple choice options.
<img width="653" height="302" alt="image" src="https://github.com/user-attachments/assets/3e0864db-f9f9-4583-bd51-690e6cbc2c87" />

---
### Problems Encountered
#### - Adding the images was a bit challenging. The links to them weren’t a png or jpeg, so I had to rework the code to let me use files from my computer instead
#### - Creating buttons that would fit all the text for the answer options was a problem at first. I had to look up how to code the buttons to have different properties so they were all the same size and had readable text
#### - Creating classes have always been a bit challenging for me, so creating the class used to create the format for the questions took a bit
#### - I wanted the questions and answer choices to be randomized for each time the quiz is played, so that took some research to get it to work how I wanted
---
