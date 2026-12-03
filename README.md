# Pokémon Card Collection Manager

## Project Overview

The Pokémon Card Collection Manager is a web-based application designed to help Pokémon card collectors organize and manage their collections digitally.

The application uses Java Spring Boot and an Oracle database to store Pokémon card information. A web interface built with Thymeleaf allows users to view their collection, add new cards, edit saved cards, and delete cards directly through the website.

The application also includes REST API endpoints for managing saved cards and searching for real Pokémon cards through the external Pokémon TCG API.

Future improvements may include better integration with external card data, additional collection-management features, and a more detailed binder-style layout.

## Features

### Completed Features (Milestones 1, 2, and 3)

- Search for real Pokémon cards using the Pokémon TCG API through a REST endpoint
- Retrieve card information in JSON format
- Store Pokémon cards persistently in an Oracle relational database
- Add, view, edit, and delete saved cards through REST endpoints
- Display saved Pokémon cards through a web interface
- Display actual Pokémon card artwork using stored image URLs
- Add new cards directly through the website
- Edit existing card information through the website
- Delete cards through the website with a confirmation message
- Navigate between collection management pages
- Use a shared CSS stylesheet for consistent webpage styling

### Planned Features

- Integrate Pokémon card searching directly into the frontend
- Automatically retrieve card details and artwork from an external API
- Improve the collection layout to resemble a Pokémon card binder
- Add card quantity and condition tracking
- Improve searching and organizing saved cards
- Further improve the website's appearance and usability

Additional features may be added depending on project progress and available time.

## Technology Stack

- **Java 21** - Primary programming language
- **Spring Boot** - Application framework for the backend and frontend integration
- **Spring Web** - REST API and webpage request handling
- **Spring Data JPA / Hibernate** - Database persistence and entity management
- **Oracle Database** - Relational database for stored Pokémon cards
- **Thymeleaf** - Server-side HTML template engine
- **HTML/CSS** - Webpage structure and styling
- **JavaScript** - Browser confirmation for deleting saved cards
- **REST/JSON** - Communication with external APIs and REST endpoints
- **Pokémon TCG API** - External source for Pokémon trading card data
- **Gradle** - Build and dependency management
- **Git/GitHub** - Version control and project repository

## Current Progress

### Milestone 1

For Milestone 1, the initial backend structure and API prototype were created.

Completed work included:

- Created the Spring Boot project
- Created the initial `PokemonCard` model
- Created a REST controller with test endpoints
- Created a service for communicating with the Pokémon TCG API
- Successfully returned JSON data through local REST endpoints
- Successfully searched for real Pokémon cards using the external Pokémon TCG API
- Set up the GitHub repository and version control

### Milestone 2

For Milestone 2, the project was expanded into a working database-backed collection management system.

Completed work included:

- Installed and configured Oracle Database
- Connected the Spring Boot application to Oracle using Spring Data JPA
- Created a database table for storing Pokémon card information
- Implemented a repository for database operations
- Updated the `PokemonCard` model to support database persistence
- Implemented REST endpoints for creating, reading, updating, and deleting saved cards
- Tested API requests using Windows PowerShell
- Verified that saved card information remains in the database after restarting the application
- Confirmed that adding, editing, and deleting cards updates the stored collection

By the end of Milestone 2, the backend allowed users to manage saved Pokémon cards through REST API requests. The next stage was to create a frontend so users could interact with the collection more easily.

### Milestone 3

For Milestone 3, the main focus was developing a functional frontend for the Pokémon Card Collection Manager.

Completed work included:

- Added Thymeleaf to the Spring Boot application
- Created a collection webpage that retrieves saved cards from Oracle
- Displayed Pokémon card information in a responsive grid
- Added support for storing image URLs in the database
- Displayed actual Pokémon card artwork on the collection webpage
- Created an Add Card form for saving new cards through the website
- Added an Edit Card page that automatically displays existing card information
- Implemented the ability to save changes to existing cards through the website
- Added Delete Card buttons with confirmation messages
- Tested adding, editing, and deleting cards through the frontend
- Created a shared CSS stylesheet for the webpages
- Improved webpage navigation and styling

The frontend is now connected to the existing Spring Boot backend and Oracle database. Users can view their saved collection and add, edit, or delete cards directly through the website without needing to use PowerShell or SQL*Plus.

The application still supports the REST API functionality developed during the previous milestones.

## Web Interface

The application runs locally at `http://localhost:8080`.

The main collection webpage can be accessed at:

`http://localhost:8080/collection`

### Webpage Routes

| Route | Description |
|---|---|
| `/collection` | View saved Pokémon cards and their artwork |
| `/collection/add` | Add a new Pokémon card |
| `/collection/edit/{id}` | Edit an existing Pokémon card |

The collection page includes buttons for adding and editing cards, along with a Delete Card button for each saved card.

When a card is added, edited, or deleted through the website, the changes are saved to the Oracle database.

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/cards` | Retrieve all saved cards |
| GET | `/api/cards/{id}` | Retrieve a saved card by ID |
| GET | `/api/cards/search?name=pikachu` | Search the external Pokémon TCG API |
| POST | `/api/cards` | Add a new card to the collection |
| PUT | `/api/cards/{id}` | Update an existing saved card |
| DELETE | `/api/cards/{id}` | Delete a saved card |

POST and PUT requests accept Pokémon card information in JSON format.

Example:

```json
{
  "name": "Pikachu",
  "setName": "Base Set",
  "cardNumber": "58/102",
  "rarity": "Common"
}
```

The `PokemonCard` model also includes an optional `imageUrl` field for storing card artwork URLs.

## Project Structure

The application uses the following structure:

- **Model** - Represents Pokémon card data and maps it to the database
- **REST Controller** - Handles API requests and returns card information
- **Web Controller** - Handles webpage requests and collection management forms
- **Service** - Handles communication with the external Pokémon TCG API
- **Repository** - Provides database access using Spring Data JPA
- **Templates** - Contains the Thymeleaf HTML webpages
- **Static Resources** - Contains the shared CSS stylesheet

The frontend and backend are part of the same Spring Boot project.

## Next Steps

The next stage of development will focus on:

1. Integrating external Pokémon card searching into the website
2. Making it easier to retrieve and save card information and artwork automatically
3. Improving the collection layout and overall appearance
4. Adding additional collection-management features, such as quantity and condition tracking
5. Further testing and polishing the application before the final submission

## Milestone 1 Video

[Watch the Milestone 1 Project Overview](https://cdnapisec.kaltura.com/p/2370711/embedPlaykitJs/uiconf_id/54949472?iframeembed=true&entry_id=1_knnwlugx)

## Milestone 2 Video

[Watch the Milestone 2 Demonstration](https://cdnapisec.kaltura.com/p/2370711/embedPlaykitJs/uiconf_id/54949472?iframeembed=true&entry_id=1_9fukl10w)

## Milestone 3 Video

[Watch the Milestone 3 Demonstration](https://cdnapisec.kaltura.com/p/2370711/embedPlaykitJs/uiconf_id/54949472?iframeembed=true&entry_id=1_pw8mrjl2)