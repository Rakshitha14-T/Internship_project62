# Implementation Plan - Transformation to Kashta-Kala (Project 62)

This plan outlines the steps to transform the existing "Paryavaran-Kavalu" environmental app into "Kashta-Kala", a premium furniture catalog and carpentry business assistant.

## User Review Required

> [!IMPORTANT]
> The package name is currently `com.example.myapplication`. I will keep it as is to avoid massive refactoring unless explicitly requested. Branding and UI will be fully updated.

> [!NOTE]
> I will reuse the existing Firebase setup but remove Google Maps and GPS logic as per requirements.

## Proposed Changes

### Identity & Branding

#### [MODIFY] [strings.xml](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/res/values/strings.xml)
- Change `app_name` to "Kashta-Kala".

#### [MODIFY] [Color.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/ui/theme/Color.kt)
- Replace environmental colors with wood-inspired tones:
    - Primary: Warm Brown (#8D6E63)
    - Secondary: Tan/Light Wood (#D7CCC8)
    - Tertiary: Dark Oak (#3E2723)
    - Background: Elegant Cream/Off-white (#F5F5F5)

#### [MODIFY] [Theme.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/ui/theme/Theme.kt)
- Apply the new color scheme to `MaterialTheme`.

### Navigation & Core Structure

#### [MODIFY] [MainActivity.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/MainActivity.kt)
- Update `AppDestinations` enum:
    - `HOME` (Dashboard)
    - `CATALOG` (Furniture showcase)
    - `ESTIMATE` (Material calculator)
    - `QUOTES` (Saved quotations)
    - `PORTFOLIO` (Completed work)
    - `PROFILE` (Business profile)
- Update `NavHost` to include new screens.
- Remove old Project 80 routes.

### Data Layer

#### [NEW] [Quote.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/core/database/src/main/java/com/mindmatrix/core/database/entity/Quote.kt)
- Entity for storing generated quotations locally.

#### [NEW] [Estimate.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/core/database/src/main/java/com/mindmatrix/core/database/entity/Estimate.kt)
- Entity for storing material estimates.

#### [MODIFY] [MindMatrixDatabase.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/core/database/src/main/java/com/mindmatrix/core/database/MindMatrixDatabase.kt)
- Add `Quote` and `Estimate` to the database.

### UI Screens

#### [MODIFY] [SplashScreen.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/ui/screens/SplashScreen.kt)
- Update branding and animations.

#### [MODIFY] [DashboardScreen.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/ui/screens/DashboardScreen.kt)
- Transform into a carpentry business dashboard with stats and shortcuts.

#### [NEW] [CatalogScreen.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/ui/screens/CatalogScreen.kt)
- Grid-based furniture showcase with categories.

#### [NEW] [EstimatorScreen.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/ui/screens/EstimatorScreen.kt)
- Calculator for wood/material requirements.

#### [NEW] [QuoteGeneratorScreen.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/ui/screens/QuoteGeneratorScreen.kt)
- Form to generate and save customer quotes.

#### [NEW] [PortfolioScreen.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/ui/screens/PortfolioScreen.kt)
- Showcase of completed projects using Firebase Storage.

#### [MODIFY] [ProfileScreen.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/ui/screens/ProfileScreen.kt) (formerly RewardsProfileScreen)
- Transform into a professional business profile.

### Cleanup

#### [DELETE] [MapScreen.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/ui/screens/MapScreen.kt)
#### [DELETE] [ReportWasteScreen.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/ui/screens/ReportWasteScreen.kt)
#### [DELETE] [VolunteerScreen.kt](file:///g:/project_Mindmatrix_62/Mindmatrix_Project_62/app/src/main/java/com/example/myapplication/ui/screens/VolunteerScreen.kt)

## Verification Plan

### Automated Tests
- Run unit tests for estimation logic (area, volume, material costs).
- Verify navigation transitions using a test script.

### Manual Verification
- Check UI branding for consistency with woodcraft theme.
- Test image upload to Firebase in the Portfolio screen.
- Verify Room DB persistence by saving and retrieving a quote.
