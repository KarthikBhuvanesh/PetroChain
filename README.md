# PetroChain Android Application

PetroChain is a decentralized supply chain platform built for the oil and commodity industry, targeting refineries, transporters, and paint business owners. The app features a luxurious, professional dark-mode-first design, built natively for Android using Kotlin and Jetpack Compose.

## Project Structure & Architecture

This project is built using **Clean Architecture** combined with the **MVVM** pattern:
- **Presentation Layer**: Built completely in Jetpack Compose. State is managed via `ViewModel` using StateFlow. 
- **Domain Layer**: Contains the core business logic (`Shipment.kt`) and the interfaces for data operations (`ShipmentRepository.kt`).
- **Data Layer**: Houses local caching via Room (`AppDatabase.kt`) and remote blockchain interactions via Web3j (`Web3jClient.kt`).

Dependency injection is managed by **Hilt**.

## How Blockchain Logic Integrates with the Kotlin Frontend

The integration of Web3 and Smart Contracts is encapsulated within the Data Layer using the `Web3j` library. Here is the interaction flow:

1. **User Action**: The Business Owner views the **Smart Contract View** (`ContractScreen.kt`) and clicks "Sign Contract".
2. **ViewModel**: The `ContractViewModel` triggers a suspend function `signContract(privateKey)` and updates the UI state to "Signing...".
3. **Domain Layer**: The request goes through `ShipmentRepository.kt`, ensuring the business rules are applied.
4. **Data Layer**: The `ShipmentRepositoryImpl` delegates the signing task to the `Web3jClient`.
5. **Blockchain Interaction (`Web3jClient.kt`)**: 
   - A connection to an Ethereum or Polygon RPC node is established: `Web3j.build(HttpService("https://polygon-rpc.com"))`.
   - The private key is used to sign a payload (or invoke a method on a deployed Smart Contract). 
   - Web3j handles building the `RawTransaction`, signing it locally, and broadcasting it to the network via `ethSendRawTransaction`.
6. **Result Handling**: The transaction hash or success/failure boolean is returned up the chain to the ViewModel, which updates the UI to show "Contract Signed Successfully on Blockchain!".

## Setup & Running the App

1. **Importing into Android Studio Panda**:
   - The project includes standard Gradle wrapper properties (`gradle/wrapper/gradle-wrapper.properties`).
   - Open Android Studio Panda and select **Open**. Navigate to this folder. Android Studio will download the correct Gradle version (8.7) and sync the project.
2. **Viewing UI Components**:
   - Navigate to `app/src/main/java/com/petrochain/presentation/` to view the UI.
   - You can open files like `DashboardScreen.kt`, `ContractScreen.kt`, `LogisticsScreen.kt`, or `WalletScreen.kt` and use the **Compose Preview** panel to see the rendered UI with mock data without needing to build the app to an emulator.

## Theme

The app uses a Custom Material 3 Theme (`PetroChainTheme`) configured in `core/theme/`. It defaults to a dark luxury theme featuring Deep Blues (`#14213D`) and Gold Accents (`#FCA311`).
