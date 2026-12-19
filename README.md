# Pokémon Card Collection Manager

## Project Overview

The Pokémon Card Collection Manager is a web-based application designed to help Pokémon card collectors organize and manage their collections digitally.

The application uses Java Spring Boot and an Oracle database to store Pokémon card information. A web interface built with Thymeleaf allows users to view their collection, add new cards, edit saved cards, delete cards, and search through their collection.

Users can also view Pokémon card artwork and track how many copies of each card they own.

The application includes REST API endpoints for managing saved cards, along with an experimental integration for retrieving card information from an external Pokémon TCG API.

## Features

### Completed Features

- Store Pokémon cards persistently in an Oracle relational database
- Add, view, edit, and delete saved cards through REST endpoints
- Display saved Pokémon cards through a web interface
- Display actual Pokémon card artwork using stored image URLs
- Add new cards directly through the website
- Edit existing card information through the website
- Delete cards through the website with a confirmation message
- Search and filter saved cards by Pokémon name, set, card number, or rarity
- Track the quantity of each Pokémon card
- Add and update card quantities through the website
- Navigate between collection management pages
- Use a shared CSS stylesheet for consistent webpage styling
- Retrieve saved card information through REST endpoints in JSON format

### Potential Future Improvements

- Integrate external Pokémon card searching directly into the frontend
- Automatically retrieve card information and artwork from an external API
- Improve the collection layout to resemble a Pokémon card binder
- Add more advanced sorting and filtering options
- Further improve the website's appearance and usability

These are possible improvements beyond the current release.

## Technology Stack

- **Java 21** - Primary programming language
- **Spring Boot** - Application framework for the backend and frontend integration
- **Spring Web** - REST API and webpage request handling
- **Spring Data JPA / Hibernate** - Database persistence and entity management
- **Oracle Database** - Relational database for stored Pokémon cards
- **Thymeleaf** - Server-side HTML template engine
- **HTML/CSS** - Webpage structure and styling
- **JavaScript** - Collection searching and deletion confirmation
- **REST/JSON** - Communication with APIs and retrieval of card information
- **External Pokémon TCG API** - Experimental integration for retrieving Pokémon card data
- **Gradle** - Build and dependency management
- **Git/GitHub** - Version control and project repository

## Project Development

### Milestone 1

For Milestone 1, the initial backend structure and API prototype were created.

Completed work included:

- Created the Spring Boot project
- Created the initial `PokemonCard` model
- Created a REST controller with test endpoints
- Created a service for communicating with the external Pokémon TCG API
- Successfully returned JSON data through local REST endpoints
- Successfully searched for real Pokémon cards using the external API during initial testing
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

By the end of Milestone 2, the backend allowed users to manage saved Pokémon cards through REST API requests.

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

The frontend was connected to the existing Spring Boot backend and Oracle database, allowing users to manage their collection without needing to use PowerShell or SQL*Plus.

### Final Release

For the final release, the main focus was improving the collection manager's usability and adding features for organizing saved cards.

Completed work included:

- Added a search bar to the collection webpage
- Implemented JavaScript filtering to search saved cards by name, set, card number, or rarity
- Added a message when no cards match the search
- Added a quantity field to the `PokemonCard` model
- Updated the Oracle database to store card quantities
- Set the default quantity to 1 for existing cards
- Updated the Add Card form to allow users to enter a quantity
- Updated the Edit Card form to allow users to change a card's quantity
- Displayed the saved quantity on each card in the collection
- Tested adding and editing cards with different quantities
- Expanded the saved collection to better demonstrate the website's layout and functionality

The final application provides a working web interface for managing a personal Pokémon card collection. Users can add cards, view their artwork, search their saved collection, edit information and quantities, and delete cards.

All saved card information is stored persistently in the Oracle database.

## Web Interface

The application runs locally at `http://localhost:8080`.

The main collection webpage can be accessed at:

`http://localhost:8080/collection`

### Webpage Routes

| Route | Description |
|---|---|
| `/collection` | View and search saved Pokémon cards |
| `/collection/add` | Add a new Pokémon card |
| `/collection/edit/{id}` | Edit an existing Pokémon card |

### Managing the Collection

From the main collection webpage, users can:

1. View saved Pokémon cards and their artwork.
2. Search for cards using the search bar.
3. Click **Add Card** to enter a new card.
4. Click **Edit Card** to update card information or quantity.
5. Click **Delete Card** to remove a saved card after confirming the action.

The search bar filters cards currently displayed on the webpage using JavaScript. It does not require an external API request.

Adding, editing, and deleting cards updates the records stored in Oracle.

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/cards` | Retrieve all saved cards |
| GET | `/api/cards/{id}` | Retrieve a saved card by ID |
| GET | `/api/cards/search?name=pikachu` | Request card information from the external Pokémon TCG API |
| POST | `/api/cards` | Add a new card to the collection |
| PUT | `/api/cards/{id}` | Update an existing saved card |
| DELETE | `/api/cards/{id}` | Delete a saved card |

POST requests accept Pokémon card information in JSON format.

Example:

```json
{
  "name": "Pikachu",
  "setName": "Base Set",
  "cardNumber": "58/102",
  "rarity": "Common",
  "quantity": 2
}
```

The `PokemonCard` model also includes an optional `imageUrl` field for storing card artwork URLs.

**External API limitation:** The external Pokémon card search endpoint worked during initial development but has recently returned server errors. It is not required for the website's collection-management features, which operate using the local Oracle database.

## Project Structure

The application uses the following structure:

- **Model** - Represents Pokémon card data and maps it to the database
- **REST Controller** - Handles API requests and returns card information
- **Web Controller** - Handles webpage requests and collection management forms
- **Service** - Handles communication with the external Pokémon TCG API
- **Repository** - Provides database access using Spring Data JPA
- **Templates** - Contains the Thymeleaf HTML webpages
- **Static Resources** - Contains the shared CSS stylesheet and client-side search functionality

The frontend and backend are part of the same Spring Boot project.

### Application Architecture

The main collection-management process follows this structure:

1. The user interacts with a webpage in their browser.
2. Spring Boot handles requests through `CollectionController`.
3. Thymeleaf displays the card information retrieved by the controller.
4. Spring Data JPA provides access to the Oracle database through `PokemonCardRepository`.
5. Oracle stores the saved Pokémon card information, including quantities and image URLs.

The separate REST controller provides JSON-based access to saved cards.

## Running the Application

The project requires Java 21 and a locally configured Oracle database.

The Spring Boot application connects to the `FREEPDB1` Oracle service using the `pokemon_user` database account.

The database password is supplied through the `POKEMON_DB_PASSWORD` environment variable rather than being stored directly in the source code.

The database schema must be configured before running the application. Existing installations also require the `QUANTITY` column added for the final release, with a default value of 1.

Once the database is configured, the application can be started through IntelliJ IDEA or Gradle.

On Windows, the Gradle wrapper can be used with:

```powershell
.\gradlew.bat bootRun
```

After Spring Boot starts, open:

`http://localhost:8080/collection`

**Note:** The Oracle database and saved collection records are stored locally and are not included in the GitHub repository. A separate Oracle database setup is required to run the project on another computer.

## Limitations and Future Improvements

The application currently focuses on manually managing a personal collection.

Users must enter card information and artwork URLs when adding cards. Although an external Pokémon TCG API integration was developed earlier, that service has not been reliable enough to use for automatic card entry in the final release.

Potential future improvements include restoring reliable external card searching, automatically retrieving artwork, and adding more advanced organization options.

## Milestone 1 Video

[Watch the Milestone 1 Project Overview](https://cdnapisec.kaltura.com/p/2370711/embedPlaykitJs/uiconf_id/54949472?iframeembed=true&entry_id=1_knnwlugx)

## Milestone 2 Video

[Watch the Milestone 2 Demonstration](https://cdnapisec.kaltura.com/p/2370711/embedPlaykitJs/uiconf_id/54949472?iframeembed=true&entry_id=1_9fukl10w)

## Milestone 3 Video

[Watch the Milestone 3 Demonstration](https://cdnapisec.kaltura.com/p/2370711/embedPlaykitJs/uiconf_id/54949472?iframeembed=true&entry_id=1_pw8mrjl2)

## Final Presentation

The final project presentation will provide an overview of the completed application, a demonstration of its working features, and an explanation of the software architecture.