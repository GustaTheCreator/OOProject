This repository contains the final project for the Object Oriented Programming class in my Computer Engineering course, made in the 2022/2023 school year.

The objective was to create a database system, using Java object principles (with a heavy focus on polymorphism), to help a fictional company, "StarThrive", manage other companies' revenue, expenses and profit. The interface and code comments are in Portuguese. The assignment is in [Enunciado.pdf](/Enunciado.pdf).

## Preview

![Menu Panel](/screenshots/menu.png)
![List Panel](/screenshots/list.png)
![Edit Panel](/screenshots/edit.png)

## Get Started

You need a JDK, version 17 or newer. Run these commands from the repository root, because the program reads its data and images from `src/`:

```
javac -encoding utf-8 -d out src/*.java
java -cp out src.Main
```

A check of the data loading and calculations, without the interface:

```
java -ea -cp out src.GestorTeste
```

## How to use

On start the program loads the options and companies from [src/data](/src/data). Missing options are created with default values. If there is no object file (`StarThrive.dat`), the companies are read from `StarThrive.txt`, and a message tells you so. The object file is written on the first save.

From the main menu you can open the options panel, open the database or exit.

In the database panel the table lists all companies. The two combo boxes at the top filter by type or category and sort by an attribute. The buttons on the left create, edit, delete and show the details of a company. "Indicadores" shows, for each company type, the highest annual revenue, lowest annual expense and highest annual profit, plus the two restaurant-category companies with the highest daily customer capacity.

The options panel changes the theme, style and fullscreen mode, and toggles autosave (on by default) and exit confirmation.

## Asset credits

The gifs included were made by [Pixel perfect](https://www.flaticon.com/authors/pixel-perfect) from [www.flaticon.com](http://www.flaticon.com/)
