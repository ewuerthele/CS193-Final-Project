# CS 193 Final Project

Creates a word search puzzle that can be played in the terminal.

## The Problem

I enjoy doing word searches, but I find that most formats online aren't really intuitive (besides Sporcle which I have to wait for others to make the ones I want). I want a way to make my own word searches and also be able to make custom word lists that will give me a playable format not just an image.

## How It Works

- When Main.java is ran, sends user to WordList.java so the user can pick their words for the grid.
- GridMaker.java takes those words and creates a word search grid (as well as adds coordinate headers and colors)
- GridSolver.java takes that grid and lets the user solve the grid in the terminal by entering coordinates
- Once solved, takes user back to Main.java and asks if they want to do another word search

![System diagram](https://github.com/ewuerthele/CS193-Final-Project/blob/088cf107cc23563bfa9f50f6d34d72cfe10702f6/CS%20193%20Final%20Project%20Flowchart.drawio.png?raw=true)

## Tech Stack

- **Language:** Java
- **Libraries:** JColor, ascii-table
- **External tools:** JSON

## Setup

1. Make sure you have git, make, and javac installed.
2. Download the project:
   ```bash
   git clone https://github.com/ewuerthele/CS193-Final-Project
   ```
3. Go into the project folder:
   ```bash
   cd CS193-Final-Project
   ```
4. Build the game:
   ```bash
   make
   ```
5. Start playing and have fun!
   ```bash
   make run
   ```

## Usage

- When you begin, you will be asked if you would like to use a preset word list or make your own. The two given presets have 5-6 words.
- If you would like to make your own list, separate each of the words by a space. Note that the current grid size is 8x8 so larger words will not be accepted. If the program can't place a word for some reason, it will let you know.
- Once you have decided your word list, you will be given a grid of letters that also has headers in yellow. These serve as your coordinate system for answering.
- To "circle" a word, enter the first and last coordinate (letter first then number). For example, if a word stretches from C4 to C7, enter "C4C7". The program will tell you if you found a new word, a word you already found, or not a word in the word list. Words can be in any direction (horizontal, vertical, diagonal, forwards, backwards).
- Once you finish, you will be told the list of words you found in order, your time elapsed, and given the option to make a new word search.
- Press ctrl-c to end the program mid-run.
## Roadmap

- [ ] Allow users to save their custom lists so they can make new puzzles if they want
- [ ] Create a custom color for the grid
- [X] Have a stopwatch
- [ ] Create a time limit mode
- [ ] Allow for customizable grid size
- [ ] Create a setting where users select whether they want words to overlap or not
- [ ] Create links/codes to share an exact puzzle with others to compare times
- [ ] Make it into a website instead of just the terminal
- [ ] Have a daily puzzle
- [ ] Create a version like GeoEarthling’s Search and Reveal quizzes on Sporcle, where only one word can be found in each of the 9 boxes (one box getting added after finding each word)
- [ ] Create an answering method for this where user just has to input the word that is now available
- [ ] Allow for customizable grid size of the search and reveal (like instead of 5x5 can have 4x4, instead of big 3x3 can have 2x4)
- [ ] Make it into a website instead of just the terminal

## Demo

https://www.loom.com/share/a8f416e60db64946bcb03094d100c641
