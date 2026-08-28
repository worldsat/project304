# DESIGN.md - Luxe Realty Design Specification

## 1. GLOBAL DESIGN TOKENS

### Color Palette (Material 3)
| Role | Hex Code | Usage |
|---|---|---|
| **Primary** | `#1A237E` | Brand color, main CTAs, active states, icons. |
| **On-Primary** | `#FFFFFF` | Text/icons on top of Primary. |
| **Secondary (CTA)** | `#303F9F` | Alternative actions, buttons, accent elements. |
| **Surface** | `#F8F9FA` | Main screen background. |
| **On-Surface** | `#1A1C1E` | High-emphasis text (Headlines, Body). |
| **Surface Variant** | `#E1E2EC` | Low-emphasis backgrounds (Card containers, Dividers). |
| **On-Surface Variant** | `#44474E` | Medium-emphasis text (Labels, Captions). |
| **Outline** | `#74777F` | Input borders, subtle dividers. |
| **Error** | `#B3261E` | Destructive actions, error states. |

### Typography (Material 3 Type Scale)
*Font Family: Inter / Sans-Serif*

| Scale | Size (sp) | Weight | Usage |
|---|---|---|---|
| **Headline Large** | 32sp | Bold | Page titles (e.g., "Saved Properties"). |
| **Title Medium** | 18sp | Semi-Bold | Card titles, Section headers. |
| **Body Large** | 16sp | Normal | Main descriptive text. |
| **Body Medium** | 14sp | Normal | Secondary info, metadata. |
| **Label Large** | 14sp | Medium | Button text, Chip labels. |
| **Label Small** | 11sp | Medium | Navigation labels, small captions. |

### Spacing & Shapes
- **Margins:** 16dp (Mobile edge-to-edge padding).
- **Section Spacing:** 24dp (Vertical gap between major sections).
- **Corner Radii:**
    - **Cards:** 16dp (`RoundedCornerShape(16.dp)`)
    - **Buttons:** 12dp (`RoundedCornerShape(12.dp)`)
    - **Input Fields:** 8dp (`RoundedCornerShape(8.dp)`)
    - **Bottom Navigation:** 24dp (Top-only radius for rounded-t-xl feel).

---

## 2. SCREEN REFERENCE GALLERY

| Screen Title | Technical ID | Structural Purpose |
|---|---|---|
| **Intro Screen** | `SCREEN_6` | High-impact hero landing with "Get Started" and "Sign In". |
| **Luxe Realty Dashboard** | `SCREEN_15` | Main discovery hub with property categories and featured listings. |
| **Search Properties** | `SCREEN_10` | Filterable property list with search bar and sort controls. |
| **Property Details** | `SCREEN_14` | Immersive view with image gallery, amenities, and booking CTA. |
| **Schedule Tour** | `SCREEN_12` | Appointment selection for in-person or video tours. |
| **Saved Properties** | `SCREEN_2` | User favorites list with quick "Schedule Tour" actions. |
| **User Profile** | `SCREEN_8` | Account settings, membership status, and activity tracking. |

---

## 3. COMPONENT-LEVEL SPECIFICATIONS

### Layout Containers
- **TopAppBar:** Center-aligned title (`CenterAlignedTopAppBar`) with `leadingIcon` (menu) and `trailingIcon` (avatar).
- **BottomNavBar:** Fixed bottom container using `NavigationBar`. High contrast active state with pill-shaped indicator.
- **Scaffold Usage:** All screens must use `Scaffold` to manage TopBar, BottomBar, and SnackBar host.
- **Listings:** Use `LazyColumn` for main feeds. Property cards within lists should use `Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)`.

### Custom Components
- **Property Card:**
    - `Box` for Image with overlay `IconButton` (Heart icon) in top-right.
    - `Column` for content: Price (Headline), Address (Body), and Spec Row (Icon + Text for Beds/Baths).
- **Filter Chips:** `FilterChip` with `selected` state using Primary color background.
- **CTA Button:** `Button` with `fillMaxWidth()`, `Primary` container color, and `Label Large` typography.

---

## 4. FIXED IMAGE ASSET REGISTRY

| Asset | Description |
|---|---|
| **Brand Logo** | Luxe Realty wordmark in Primary color (Navy). |
| **Hero Estate** | High-fidelity sunset view of a modern hillside villa (Used in Intro/Dashboard). |
| **Property Gallery** | Interior and exterior high-res photos (Modern, Minimalist, Luxury). |
| **User Avatar** | Professional headshot for the profile section. |
| **Amenity Icons** | Material Symbols: `bed`, `bathtub`, `straighten`, `pool`, `garage`. |

---

## 5. AI IMPLEMENTATION SPECIAL INSTRUCTIONS

> **Architectural Rules:**
> - Follow **MVVM (Model-View-ViewModel)** pattern.
> - Use **State-driven UI**: Components must observe `StateFlow` or `mutableStateOf`.
> - **Material 3 Only:** Strictly use `androidx.compose.material3` components and `MaterialTheme` tokens.
>
> **Visual Guidance:**
> - **CTA Buttons:** Must always use hex `#1A237E`.
> - **Image Aspect Ratios:** Property cards use `16:9`, Hero images use `4:3`.
> - **Interactions:** Use `animateContentSize()` for expanding/collapsing sections (e.g., Search Filters).
> - **Transitions:** Implement slide-in transitions between navigation destinations using `Navigation Component for Compose`.
