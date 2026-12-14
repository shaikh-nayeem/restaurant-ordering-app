# Nayeem Food Kitchen: Restaurant Ordering App

An Android app where customers browse a food menu, add dishes to a cart, check out and place an order. Admins have their own sign-up and login screens.

University assignment for **Mobile Computing (BCS-515)**, Bachelor of Computer Science. I designed the screens in **Figma** first, then built them in **Android Studio** with Java and XML.

## Screens

<p>
  <img src="screenshots/01-welcome.png" width="180" alt="Welcome">
  <img src="screenshots/02-sign-up.png" width="180" alt="Sign up">
  <img src="screenshots/03-login.png" width="180" alt="Login">
  <img src="screenshots/04-home.png" width="180" alt="Home menu">
  <img src="screenshots/05-checkout-one-item.png" width="180" alt="Checkout with one item">
  <img src="screenshots/06-checkout.png" width="180" alt="Checkout">
  <img src="screenshots/07-order-success.png" width="180" alt="Order success">
  <img src="screenshots/08-admin-sign-up.png" width="180" alt="Admin sign up">
  <img src="screenshots/09-admin-login.png" width="180" alt="Admin login">
</p>

## Features

- **Welcome screen** that opens the sign-up page after 3 seconds
- **Sign up and login** for customers, with empty-field checks
- **Home menu** with search, categories (breakfast, lunch, dinner) and food cards with prices
- **Checkout** showing items, shipping, payment, taxes and the total
- **Order success** page with a logout button that returns to login
- **Admin sign up and login** as a separate account type

## User flow

![User flow](docs/flowchart.jpg)

## Tech used

| Area | Used |
|---|---|
| Language | Java |
| UI | Android XML layouts |
| Design | Figma |
| IDE | Android Studio |

## Project structure

```
app/src/main/
├── java/com/example/myapplication_1/   # 8 Activities (one per screen)
└── res/
    ├── layout/                          # 8 screen layouts
    └── drawable/                        # Food and background images
```

This repo holds the app's Java and XML source files. Login and checkout use sample checks only (no database), as the assignment focused on screens and navigation.

## What I learned

- Designing an app in Figma before coding it
- Building multi-screen Android apps with Activities, Intents and XML layouts
- Handling user input and showing feedback with Toast messages
