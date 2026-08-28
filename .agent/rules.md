# LUXE REALTY Android Project Rules

You are an Expert Senior Android Developer. Build this **Luxe Realty** real-estate browsing application as a production-quality, compile-ready, responsive **Jetpack Compose + Material 3** app.

The visible brand in the supplied mobile references is **LUXE REALTY** / **Luxe Realty**. Preserve the exact casing shown on each reference screen instead of normalizing all screens to one typography treatment.

Follow these rules strictly.

---

## 1. SOURCE OF TRUTH AND REFERENCE PRIORITY

Before implementing or modifying UI, inspect the current project design specification and all supplied mobile references.

Reference priority, from highest to lowest:

1. The supplied mobile screenshot for the current screen.
2. The structured design-token/front-matter section in `DESIGN.md` / `design.md`.
3. The actual local image files in the Android project asset/resource folders.
4. Any supplied Stitch/reference `code.html` file, but only for semantic structure and visible copy.
5. Prose descriptions in the design document when they do not conflict with structured tokens or screenshots.

Current supplied visual references:

- `luxe_realty_dashboard.png` -> Home / Explore dashboard
- `property_details.png` -> Property Details for The Beverly Modern
- `saved_properties.png` -> Saved Properties
- `schedule_tour.png` -> Schedule a Tour
- `search_properties.png` -> Search Properties with filters and results
- supplied User Profile mobile screenshot -> `SCREEN_8` / Profile

The supplied `DESIGN.md` also lists `SCREEN_6` -> Intro Screen. Its dedicated screenshot has **not** been supplied yet, and the user has explicitly stated that the Intro reference will be added later. Treat Intro as intentionally deferred: do not design or implement a guessed Intro screen from the one-line design-document description alone.

Important:

- Use screenshots as the primary visual reference for hierarchy, spacing, image crop, card geometry, active states, typography emphasis, bottom action placement, and mobile proportions.
- If `code.html` exists, it is a design/reference artifact only. Never copy it into the Android app, never render it, and never use it as a runtime dependency.
- Never use `WebView`, HTML, CSS, JavaScript UI, Tailwind, or a web rendering layer.
- Translate the references into native Compose components.
- Do not redesign the application into a generic real-estate template.
- Do not invent remote property APIs, authentication, payments, agent backends, maps infrastructure, or booking services only to make a visible control work.

### Preserve reference-specific differences

The supplied references contain small visual/navigation differences between screens. Do not silently normalize them if doing so makes a screen visually less accurate.

Examples:

- Home shows the brand as `LUXE REALTY` and uses an icon-focused bottom navigation treatment.
- Search shows bottom-navigation labels `Home`, `Search`, `Saved`, `Profile`.
- Saved Properties shows a different visible bottom-navigation label set: `Explore`, `Saved`, `Tours`, `Profile`.
- Schedule a Tour intentionally shows a neutral image placeholder in the property summary card even though property photography exists elsewhere.

Preserve these reference-specific states unless the user explicitly asks to make the whole application navigation visually uniform.

### Resolve design-document inconsistencies correctly

If the design document and screenshot disagree:

- prefer the screenshot for visible composition and spacing;
- prefer structured design tokens for exact semantic colors and typography values;
- do not copy old Brew & Hearth colors, fonts, spacing, or coffee-specific rules into this project;
- never guess an exact hex value or font filename when `design.md` or local resources can provide the real value.

---

## 2. NATIVE ANDROID ARCHITECTURE

This is a **native Android app only**.

Use:

- Kotlin
- Jetpack Compose
- Material 3
- Single Activity architecture
- MVVM
- Unidirectional Data Flow
- immutable UI state
- `StateFlow`
- lifecycle-aware state collection with `collectAsStateWithLifecycle()` at route level

Architecture rules:

- Screen-level and reusable Composables should remain stateless whenever practical.
- Pass state down and events up.
- Reusable components must not directly own a `NavController`, repository, ViewModel, or mutable application state.
- Keep property catalog data, saved state, active filters, sort state, selected schedule date/time/type, and local demo actions in ViewModels/repositories or one centralized local data source.
- Use a Material 3 `Scaffold` at each screen root to coordinate top app bars, bottom navigation, snackbar hosting, and docked bottom actions.
- Do not introduce a DI framework unless the existing project already uses one.
- Preserve the actual Android project's package structure.
- Avoid unnecessary abstractions, but do not place all UI, navigation, and business logic in one Composable.
- Use stable IDs for every property and for filter/schedule selections.

Recommended separation:

- `data/` -> centralized local demo/reference property data
- `model/` -> property, filter, schedule, amenity, saved-state models
- `ui/home/`
- `ui/search/`
- `ui/saved/`
- `ui/detail/`
- `ui/tour/`
- `ui/profile/` -> full Profile implementation based on the supplied `SCREEN_8` mobile reference
- `ui/components/`
- `ui/theme/`
- `viewmodel/`

Adapt names to the existing project instead of forcing a new package tree.

---

## 3. TYPE-SAFE NAVIGATION

Use one centralized Compose `NavHost` and modern type-safe destinations with `@Serializable`.

Do **not** create string route constants.

Required destinations:

- `Home`
- `Search(initialQuery: String? = null, showFilters: Boolean = false)`
- `Saved`
- `Profile`
- `PropertyDetail(propertyId: String)`
- `ScheduleTour(propertyId: String)`

Supporting destinations only if needed by the existing project/reference navigation:

- `Tours`

`Profile` is now a fully referenced required destination. Reproduce the supplied User Profile screenshot closely, including Sarah Jenkins, Premium Member / Joined 2021 metadata, the saved/tour summary cards, settings groups, Sign Out treatment, and Profile-active bottom navigation.

`Intro` is intentionally deferred until its actual screenshot is supplied. Do not create a guessed `Intro` destination or make it the start destination solely because `DESIGN.md` lists `SCREEN_6`. If the project does not already contain a real Intro implementation, continue to use the existing Home/Explore launch flow for now.

### Bottom navigation reference behavior

The supplied references are not fully uniform. Preserve the screenshot-specific visual treatment.

#### Home

Visible concepts:

- Home / Explore
- Search
- Saved
- Profile

Home is active. The selected state uses the pale-blue rounded container visible in the screenshot.

#### Search

Visible labels:

- Home
- Search
- Saved
- Profile

Search is active.

#### Saved

Visible labels:

- Explore
- Saved
- Tours
- Profile

Saved is active.

#### Profile

Visible labels:

- Explore
- Saved
- Tours
- Profile

Profile is active. Match the pale-blue rounded/circular selected indicator and the compact label treatment shown in the supplied Profile screenshot.

Rules:

- Use a reusable stateless bottom-navigation component with a configurable reference variant rather than duplicating layout code.
- Use `launchSingleTop`, state restoration, and state saving for top-level destinations where appropriate.
- Use slide-in/slide-out destination transitions through Navigation Compose when the existing navigation version supports them cleanly.
- Hide bottom navigation on Property Details and Schedule a Tour.
- Route Composables receive typed callbacks instead of passing `NavController` into reusable components.
- No full standalone Tours-list screenshot is supplied. Keep only that supporting destination reference-limited if the navigation requires it; do not invent a large unsupported Tours management flow.

### Home-to-search behavior

- Tapping the Home search field navigates to Search and may pass the entered query.
- Tapping the Home filter button navigates to Search with filters expanded.
- `View All` from Featured Properties navigates to Search rather than opening an unrelated screen.

---

## 4. LOCAL IMAGE ASSET CONTRACT - STRICT

Use the user's real local property images. Do not substitute downloaded or AI-generated real-estate photography.

The supplied asset-folder reference contains these files:

| Local file | Android resource | Intended use |
|---|---|---|
| `skyline_blvd_apt_manhattan.jpg` | `R.drawable.skyline_blvd_apt_manhattan` | Search -> Skyline Blvd, Apt 42B |
| `azure_way_beverly_hills.jpg` | `R.drawable.azure_way_beverly_hills` | Search -> Azure Way |
| `lofts_ave_unit_seattle.jpg` | `R.drawable.lofts_ave_unit_seattle` | Search -> Lofts Ave, Unit 12 |
| `park_avenue_penthouse.jpg` | `R.drawable.park_avenue_penthouse` | Saved -> Park Avenue Penthouse |
| `palm_drive_coral_gables.jpg` | `R.drawable.palm_drive_coral_gables` | Search -> Palm Drive, Coral Gables |
| `pacific_coast_hwy_malibu.jpg` | `R.drawable.pacific_coast_hwy_malibu` | Saved -> Pacific Coast Hwy, Malibu |
| `trousdale_estates_beverly_hills.jpg` | `R.drawable.trousdale_estates_beverly_hills` | Saved -> Trousdale Estates |
| `historic_townhouse.jpg` | `R.drawable.historic_townhouse` | Home Recommended -> Historic Townhouse |
| `industrial_arts_loft.jpg` | `R.drawable.industrial_arts_loft` | Home Recommended -> Industrial Arts Loft |
| `oakwood_retreat.jpg` | `R.drawable.oakwood_retreat` | Home Recommended -> Oakwood Retreat |
| `skyline_penthouse.jpg` | `R.drawable.skyline_penthouse` | Home Featured -> Skyline Penthouse |
| `the_beverly_modern.jpg` | `R.drawable.the_beverly_modern` | Home Featured -> The Beverly Modern |
| `the_beverly_modern2.jpg` | `R.drawable.the_beverly_modern2` | Property Details hero -> The Beverly Modern |
| `user_profile` (use actual supplied file extension) | `R.drawable.user_profile` | User avatar / Profile portrait -> Sarah Jenkins and circular top-bar avatar treatment |

### Import rules

- Keep these filenames exactly as listed.
- If they are outside the Android module, copy them into a local Android resource folder such as `app/src/main/res/drawable-nodpi/`.
- Do not rename them to generic names such as `house1`, `image2`, or `property_img`.
- Do not invent additional photo resource names.
- Do not download Stitch/Google-hosted or arbitrary web images at runtime.
- Final production UI code must not depend on remote reference image URLs.
- Preserve aspect ratio.
- Never stretch photography.
- Use `ContentScale.Crop` where the screenshot clearly crops the photo.
- Preserve architectural focal points when cropping: facade, pool, skyline, coastline, room composition, or primary structure.

### Image loading

These are static local images.

- Prefer `painterResource()`.
- Do not add Coil solely for these resources.
- If the existing project already uses Coil consistently, it may remain, but do not add a second image-loading strategy unnecessarily.

### Known missing visual assets

The supplied assets now include a dedicated `user_profile` image for the Luxe Realty user/avatar treatment. Use it as the grounded local source for the Sarah Jenkins portrait and small circular avatar treatment where the references show that same user identity.

The supplied asset-folder screenshot/design package still does **not** show an obvious grounded local file for:

- the tablet/map photograph shown in the Property Details Location section;
- a standalone Luxe Realty logo file.

`DESIGN.md` names `Brand Logo`, `Hero Estate`, and `User Avatar` in its fixed image asset registry, but those are semantic asset descriptions rather than guaranteed Android filenames. `user_profile` is now the grounded avatar file.

Therefore:

- first inspect the real Android resource folders and the complete design/reference package for any additional matching files;
- use `R.drawable.user_profile` for Sarah Jenkins and for small circular avatar treatments where the same reference user is shown;
- do not invent `profile.jpg`, `avatar.jpg`, `map.jpg`, `logo.png`, or similar filenames;
- do not reuse an unrelated property image as a map or logo;
- if Home/Search/Saved top bars use the same visible headshot treatment, reuse `user_profile` instead of generating a new avatar resource;
- if no matching local map/location image exists, use a neutral static Compose location placeholder;
- use the text wordmark when no real logo file exists;
- clearly report missing assets rather than silently substituting downloaded content.

### Schedule Tour placeholder rule

The Schedule a Tour reference intentionally shows a lavender/neutral image placeholder inside the property summary card.

- Preserve that placeholder treatment unless a later reference explicitly replaces it with a real property photo.
- Do not automatically insert `the_beverly_modern2.jpg` there just because it exists.

---

## 5. DESIGN TOKENS, COLORS, TYPOGRAPHY, AND BRANDING

Follow the supplied `DESIGN.md` exactly for theme-level values. Define these values once in the Compose theme and consume semantic `MaterialTheme` roles instead of repeating raw colors throughout screen Composables.

### Material 3 color tokens

| Role | Exact value | Primary usage |
|---|---:|---|
| `primary` | `#1A237E` | Brand color, main CTAs, selected states, important icons |
| `onPrimary` | `#FFFFFF` | Text/icons on Primary |
| `secondary` | `#303F9F` | Alternative actions and accent elements |
| `surface` | `#F8F9FA` | Main screen background and primary light surfaces |
| `onSurface` | `#1A1C1E` | High-emphasis titles/body text |
| `surfaceVariant` | `#E1E2EC` | Low-emphasis containers and dividers |
| `onSurfaceVariant` | `#44474E` | Secondary text, labels, metadata |
| `outline` | `#74777F` | Input borders and subtle dividers |
| `error` | `#B3261E` | Destructive/error state |

Rules:

- Treat `#1A237E` as the canonical Luxe Realty navy.
- CTA buttons must use `#1A237E`, as explicitly required by `DESIGN.md`.
- Use `#F8F9FA` as the default light screen background where the reference does not show a separate white card surface.
- Do not substitute the old Brew & Hearth palette or another indigo palette.
- Do not hardcode these values independently in individual screens; expose them through the app theme/design-token layer.
- The screenshots include dark-green property badges and orange rating stars that are not assigned exact hex values in `DESIGN.md`. Keep those as centralized reference accent tokens if needed; match the screenshot visually and do not scatter ad-hoc green/orange literals across components.

### Typography

The intended font family is **Inter / Sans-Serif**.

Use the supplied Material 3 type scale:

| Role | Size | Weight | Usage |
|---|---:|---|---|
| Headline Large | `32sp` | Bold | Page titles such as `Saved Properties` |
| Title Medium | `18sp` | Semi-Bold | Card titles and section headers |
| Body Large | `16sp` | Normal | Main descriptive text |
| Body Medium | `14sp` | Normal | Secondary information and metadata |
| Label Large | `14sp` | Medium | Buttons and chips |
| Label Small | `11sp` | Medium | Bottom navigation labels and small captions |

Font rules:

- First inspect `app/src/main/res/font/`.
- If Inter exists locally, construct the Compose `FontFamily` from the actual resource names.
- Do not guess Inter resource filenames.
- Do not download fonts at runtime or add a web font dependency.
- If Inter is unavailable, use the existing project/system sans-serif fallback and keep the app compile-ready.
- The screenshot remains authoritative for hierarchy. For unusually prominent titles such as `The Beverly Modern`, a screen-specific style may scale above `TitleMedium`, but it should still derive from the app typography system rather than a random one-off font treatment.

### Spacing and shapes

Use the exact global values from `DESIGN.md` as the default system:

- mobile horizontal edge margin: `16.dp`
- major section spacing: `24.dp`
- card corner radius: `16.dp`
- button corner radius: `12.dp`
- input-field corner radius: `8.dp`
- bottom-navigation top corner radius: `24.dp`

These are defaults, not an instruction to erase clearly different screenshot geometry. If a specific overlay control is circular or a chip is pill-shaped in the screenshot, preserve that reference shape.

### Image aspect ratios

`DESIGN.md` defines:

- property card imagery: `16:9`
- hero imagery: `4:3`

Use those ratios where the screenshot and component role agree. Do not stretch an image to force the ratio; use `ContentScale.Crop` and clip it to the appropriate rounded shape.

### Material 3 component guidance

Follow the design specification where it does not conflict with the screenshots:

- use `CenterAlignedTopAppBar` for the standard Luxe Realty top bar pattern with menu leading action and avatar trailing action;
- use Material 3 `NavigationBar` for bottom navigation;
- use Material 3 `FilterChip` for selectable filter/category chips where practical;
- use `Button` for primary full-width CTAs;
- use `LazyColumn` for long listing feeds;
- screen roots should use `Scaffold` to coordinate top bars, bottom bars, snackbars, and docked actions;
- use `animateContentSize()` for expanding/collapsing filter sections, especially Search filters;
- use Compose Navigation destination transitions with slide-in/slide-out behavior when supported by the project's Navigation version; do not add a third-party animation library only for this.

### Branding

- Visible brand text is `LUXE REALTY` on Home/Search and `Luxe Realty` on Saved.
- Preserve screenshot-specific capitalization.
- `DESIGN.md` names a `Brand Logo` asset concept, but the supplied asset-folder reference currently shows no explicit logo file. Do not invent a logo resource name. Use the visible text wordmark unless a real local logo file is present.
- `DESIGN.md` also describes `Hero Estate` and `User Avatar` asset concepts. These descriptions do not authorize invented filenames or remote image downloads. Resolve them only from real local resources if such files exist.

---

## 6. REQUIRED SCREEN IMPLEMENTATION

### 6.1 Home / Luxe Realty Dashboard

Follow `luxe_realty_dashboard.png` closely.

Preserve the mobile composition:

- top app bar with hamburger icon on the left;
- centered/near-centered `LUXE REALTY` wordmark;
- circular avatar treatment on the right;
- large rounded search field;
- separate square/rounded navy filter button with sliders/tune icon;
- horizontally arranged property-type chips;
- `Featured Properties` heading and `View All` action;
- two large featured image cards;
- `Recommended for You` section;
- stacked recommendation cards;
- bottom navigation with Home active.

#### Home search and type chips

Visible Home search placeholder:

`Search city, neighborhood, or...`

Visible chips:

- `All` selected by default
- `House`
- `Villa`
- `Apartment`

Rules:

- selected chip uses dark navy fill with white text;
- unselected chips use white/light surface and subtle outline;
- use horizontal scrolling if compact width requires it;
- chip selection updates visible local state; no network request.

#### Featured Properties

**The Beverly Modern**

- price: `$4,250,000`
- title: `The Beverly Modern`
- location: `Beverly Hills, CA`
- beds: `5 Beds`
- baths: `6 Baths`
- image: `the_beverly_modern`
- badge: `Featured`
- favorite action in a white circle at upper-right

**Skyline Penthouse**

- price: `$2,100,000`
- title: `Skyline Penthouse`
- location: `Downtown, NY`
- image: `skyline_penthouse`
- favorite action in a white circle at upper-right

Visual rules:

- use large photographic cards;
- place text over a dark lower gradient where shown;
- preserve strong image crop and rounded corners;
- keep price/title/location readable over photography;
- do not stretch images.

Interactions:

- tapping The Beverly Modern opens `PropertyDetail("the_beverly_modern")`;
- favorite toggles shared local saved state;
- `View All` navigates to Search;
- do not make a visible favorite button a no-op.

#### Recommended for You

**Oakwood Retreat**

- price: `$1,450,000`
- title: `Oakwood Retreat`
- rating: `4.9`
- address/location: `123 Maple St, Austin, TX`
- beds: `3 Beds`
- baths: `2.5 Baths`
- area: `2,400 sqft`
- badge: `New Build`
- image: `oakwood_retreat`

**Industrial Arts Loft**

- price: `$895,000`
- title: `Industrial Arts Loft`
- rating: `4.7`
- location: `Arts District, LA`
- beds: `1 Bed`
- baths: `1 Bath`
- area: `1,200 sqft`
- image: `industrial_arts_loft`

**Historic Townhouse**

- price: `$3,150,000`
- title: `Historic Townhouse`
- rating: `4.8`
- location: `Back Bay, Boston`
- beds: `4 Beds`
- baths: `3.5 Baths`
- area: `3,800 sqft`
- image: `historic_townhouse`

Recommendation card rules:

- image occupies the upper portion of the card;
- body remains white/light;
- price uses strong navy emphasis;
- rating appears at the right with an orange star;
- metadata uses small property icons;
- favorite action remains a circular overlay at image upper-right;
- use dividers and spacing matching the screenshot.

---

### 6.2 Property Details - The Beverly Modern

Follow `property_details.png` closely.

Preserve:

- full-width top hero image using `the_beverly_modern2`;
- circular Back action at upper-left;
- circular Share and Favorite actions at upper-right;
- small carousel indicator dots over the bottom of the hero;
- no bottom navigation;
- `NEW LISTING` badge;
- title `The Beverly Modern`;
- price `$4,250,000`;
- location `Beverly Hills, CA`;
- divider;
- three large stat cards;
- About this property section;
- `READ MORE` action;
- Amenities 2-column grid;
- Location section;
- fixed/docked bottom action area with `Schedule Tour` and `Contact`.

#### Stats

- `5` / `BEDS`
- `6` / `BATHS`
- `4,500` / `SQFT`

Use the closest available Material icons for bed, bath/shower, and area/square-footage concepts.

#### About this property

Preserve the supplied copy:

`Experience the pinnacle of luxury living in this architectural masterpiece nestled in the heart of Beverly Hills. The Beverly Modern offers seamless indoor-outdoor living with floor-to-ceiling glass walls that retract to reveal stunning panoramic views of the city skyline.`

`Meticulously designed with premium finishes throughout, including imported Italian marble, custom European cabinetry, and state-of-the-art smart home technology. The expansive master suite features a private terrace, dual walk-in closets, and a spa-like en-suite bath designed for ultimate relaxation.`

`READ MORE` must visibly toggle expanded/collapsed local text state if the body is initially constrained. Do not leave it as an empty lambda.

#### Amenities

Visible amenities:

- Pool
- Gym
- Parking
- WiFi

Use a 2-column grid with light rounded cells and navy icons.

#### Location

- Preserve the rounded map/location preview area shown below `Location`.
- If the exact local tablet/map image is unavailable, use a neutral location placeholder rather than a remote image or unrelated property photo.
- Do not add Google Maps SDK solely to reproduce a static reference image.

#### Hero gallery indicators

The screenshot shows four small indicator dots.

- If the project/design package supplies multiple real gallery assets, a pager may use them.
- If only one or two Beverly Modern images exist locally, do not duplicate images to fake a four-photo gallery.
- It is acceptable to preserve the four passive visual indicator dots while using the real local hero image, unless the user later supplies the missing gallery assets.

Interactions:

- Back returns to the previous route.
- Favorite toggles shared local saved state.
- Share uses a native Android share intent with locally available property text; do not require a fake web URL.
- `Schedule Tour` navigates to `ScheduleTour(propertyId)`.
- `Contact` opens a small local Compose dialog/sheet; do not invent a phone number, email address, agent profile, or backend.

---

### 6.3 Saved Properties

Follow `saved_properties.png` closely.

Preserve:

- top app bar with hamburger icon;
- `Luxe Realty` wordmark;
- circular avatar treatment;
- very large multi-line title `Saved Properties`;
- subtitle `You have 4 curated properties saved.`;
- sort chips;
- large saved-property cards with image, badge, white favorite button, details, and `Schedule Tour` CTA;
- bottom navigation with Saved active.

#### Sort chips

- `Recent` selected by default
- `Price Low-High`
- `Price High-Low`

Interactions:

- sort the currently available local saved-property list;
- never make the chips decorative-only;
- do not call a remote service.

#### Reference saved cards visible in the screenshot

**Trousdale Estates**

- badge: `New Construction`
- price: `$8,450,000`
- address: `1234 Trousdale Estates, Beverly Hills, CA 90210`
- beds: `5 Beds`
- baths: `7 Baths`
- area: `8,200 Sqft`
- image: `trousdale_estates_beverly_hills`

**Park Avenue Penthouse**

- price: `$12,900,000`
- address: `432 Park Avenue, Penthouse 82, New York, NY`
- beds: `4 Beds`
- baths: `5.5 Baths`
- area: `4,500 Sqft`
- image: `park_avenue_penthouse`

**Pacific Coast Hwy / Malibu property**

- badge: `Price Reduced`
- price: `$6,200,000`
- address: `789 Pacific Coast Hwy, Malibu, CA 90265`
- beds: `3 Beds`
- baths: `4 Baths`
- area: `3,800 Sqft`
- image: `pacific_coast_hwy_malibu`

Important:

- The screenshot says 4 saved properties while only three cards are visible in the captured viewport.
- Do **not** invent a fourth property solely to satisfy the subtitle.
- If `design.md` or another supplied reference defines the fourth saved property, include it.
- Otherwise preserve the visible subtitle as reference copy and the three supplied visible cards.

Interactions:

- heart toggles local saved state and removes/restores the card as appropriate;
- Schedule Tour opens `ScheduleTour(propertyId)` for that property;
- if count is dynamically derived only after user interaction, use the real current local state rather than fabricating hidden records.

---

### 6.4 Schedule a Tour

Follow `schedule_tour.png` closely.

Preserve:

- top bar with Back icon and centered `Schedule a Tour` title;
- large rounded property summary card;
- neutral/lavender image placeholder with image icon;
- property title `The Beverly Modern` in the reference state;
- location `Beverly Hills, CA`;
- `Select Date` section;
- horizontally scrollable date cards;
- `Select Time` section;
- time buttons in a responsive grid;
- `Tour Type` section;
- two large type cards;
- fixed/docked `Confirm Booking` button at bottom;
- no bottom navigation.

#### Reference date state

- `OCT 24` / `Tue` selected
- `OCT 25` / `Wed`
- `OCT 26` / `Thu`
- `OCT 27` / `Fri`
- preserve additional partially visible date behavior with horizontal scrolling if more reference data exists

Do not replace these reference dates with the current real-world date simply because the app is run later.

#### Reference time state

- `9:00 AM` selected
- `10:30 AM`
- `1:00 PM`
- `3:30 PM`
- `5:00 PM` disabled

#### Tour Type

- `In-Person` selected by default
- `Video Call` unselected

Interactions:

- date selection updates selected local state;
- disabled time cannot be selected;
- time selection updates selected local state;
- tour type selection updates selected local state;
- Back returns to the previous screen;
- `Confirm Booking` opens a local success/confirmation dialog or bottom sheet summarizing the selected property/date/time/type;
- do not implement a real booking backend, calendar API, payment step, or agent service unless explicitly requested.

For Schedule Tour launched from other saved properties:

- reuse the same screen structure;
- substitute only property title/location from centralized data already known for that property;
- keep the summary image placeholder unless a later reference says otherwise;
- do not invent new descriptive content.

---

### 6.5 Search Properties

Follow `search_properties.png` closely.

Preserve:

- top app bar with hamburger, `LUXE REALTY`, and circular avatar treatment;
- rounded search field with placeholder `Search by location or zip`;
- filters panel expanded in the reference state;
- animated expand/collapse behavior for the filters container using `animateContentSize()` when the panel visibility changes;
- `Filters` title and `Reset` action;
- Property Type chips;
- Price Range slider;
- Min and Max value fields/boxes;
- Bedrooms chips;
- Amenities checkboxes;
- large `Apply Filters` button;
- `12 Properties Found` row;
- `Recommended` sort selector;
- stacked result cards;
- pagination controls;
- bottom navigation with Search active.

#### Reference filter state

Property Type:

- `House` selected
- `Villa`
- `Apartment`
- `Studio`

Price Range:

- Min: `$500,000`
- Max: `$2,500,000`

Bedrooms:

- `1`
- `2`
- `3` selected
- `4+`

Amenities:

- `Pool` checked
- `Gym` unchecked
- `Parking` checked
- `Garden` unchecked

Rules:

- use local immutable filter state;
- `Reset` restores the supplied reference filter state;
- `Apply Filters` applies filters to the available local property catalog;
- do not fake a server request;
- preserve the exact screenshot state on initial launch even if visible first-page listings appear broader than the current filter values;
- after the user changes filters and presses Apply, local results may update normally.

#### Search result cards visible on page 1

**Azure Way**

- badge: `New Construction`
- price: `$2,450,000`
- address: `123 Azure Way, Beverly Hills, CA`
- beds: `4 Beds`
- baths: `3.5 Baths`
- area: `3,200 sqft`
- image: `azure_way_beverly_hills`

**Skyline Blvd, Apt 42B**

- price: `$1,850,000`
- address: `88 Skyline Blvd, Apt 42B, Manhattan, NY`
- beds: `2 Beds`
- baths: `2 Baths`
- area: `1,800 sqft`
- image: `skyline_blvd_apt_manhattan`

**Palm Drive, Coral Gables**

- price: `$4,100,000`
- address: `450 Palm Drive, Coral Gables, FL`
- beds: `5 Beds`
- baths: `4.5 Baths`
- area: `4,500 sqft`
- image: `palm_drive_coral_gables`

**Lofts Ave, Unit 12**

- badge: `Open House`
- price: `$950,000`
- address: `200 Lofts Ave, Unit 12, Seattle, WA`
- type/stat: `Studio`
- baths: `1 Bath`
- area: `850 sqft`
- image: `lofts_ave_unit_seattle`

Result-card rules:

- image on top;
- white/light details body;
- strong navy price;
- compact address text;
- stats row with small icons;
- green badge when present;
- circular favorite button at image upper-right;
- rounded card container with spacing matching the screenshot.

#### Pagination

Visible controls:

- previous arrow
- `1` selected
- `2`
- `3`
- next arrow

The screenshot indicates `12 Properties Found`, but only the first visible page is fully specified.

Therefore:

- do not invent eight extra property records solely to make pages 2 and 3 look populated;
- if the design package contains the remaining records, use them;
- otherwise page changes must still produce a visible local state change or honest empty/reference-limited state rather than silently doing nothing.

#### Sort selector

The visible selection is `Recommended`.

- Do not invent a long sort menu unless `design.md` or supplied data defines it.
- If no extra sort options are supplied, a one-option menu is acceptable for the reference implementation.

### 6.6 User Profile - Sarah Jenkins

Follow the newly supplied `SCREEN_8` User Profile mobile screenshot closely.

Preserve the overall composition:

- light `Surface` page background;
- top bar with `Luxe Realty` aligned on the left and a small circular user avatar on the right;
- **no hamburger/menu icon is visible on this Profile reference**, so do not force the generic menu-leading `CenterAlignedTopAppBar` pattern onto this screen;
- large white profile identity card;
- large centered circular portrait;
- `Sarah Jenkins`;
- membership metadata row with `Premium Member` chip and `Joined 2021`;
- centered profile bio;
- compact navy `Edit Profile` button with edit icon;
- two white summary/stat cards;
- grouped white settings/action containers;
- full-width outlined `Sign Out` action near the bottom;
- bottom navigation with `Profile` active.

#### Exact Profile reference copy

Name:

- `Sarah Jenkins`

Membership metadata:

- `Premium Member`
- `Joined 2021`

Bio:

`Looking for a modern beachfront property with panoramic views. Prefer locations with easy access to high-end dining and cultural centers.`

Primary action:

- `Edit Profile`

Summary cards:

- `Saved Properties` -> `12`
- `Tours Scheduled` -> `3`

Section `Personal Info`:

- `Account Details`
- `Payment Methods`
- `Linked Accounts`

Section `My Activity`:

- `Tour History`
- `My Listings`

Section `Preferences`:

- `Notifications`
  - supporting text: `Email, Push`
  - switch ON in the initial reference state
- `Dark Mode`
  - switch OFF in the initial reference state
- `Language`
  - current value: `English`

Section `Support`:

- `Help Center`
- `Contact Us`

Bottom destructive action:

- `Sign Out`

#### Profile visual rules

- The main identity card and grouped row containers are white, rounded, and visually elevated only very subtly against the `#F8F9FA` background.
- Keep the large portrait circular and centered. Do not stretch or square-crop it.
- `Premium Member` uses a small soft indigo/lavender pill with a membership-style icon. Its exact pale accent is not defined by `DESIGN.md`; centralize it as a Profile reference accent rather than scattering a hardcoded color.
- The stat cards show label/value content on the left and a pale-blue circular icon container on the right.
- `Saved Properties` uses a favorite/heart concept; `Tours Scheduled` uses a calendar concept.
- Section titles are left-aligned and separated from the grouped card below by compact spacing.
- Action rows use a small light-gray circular icon container on the left, text in the middle, and chevron on the right when the row navigates/opens details.
- Keep thin dividers between rows inside each grouped container.
- Notification and Dark Mode rows end with Material 3 switches rather than chevrons.
- The Language row shows `English` before its chevron.
- `Sign Out` is an outlined full-width action with red/error-colored icon and text, not a filled navy CTA.
- Bottom navigation labels are exactly `Explore`, `Saved`, `Tours`, `Profile`; Profile is selected using the pale-blue active treatment shown in the screenshot.

#### Profile interactions

Important controls must not be no-ops:

- `Edit Profile` opens a local Compose dialog or modal sheet prefilled with the existing `Sarah Jenkins` profile data. No account backend is required.
- `Account Details`, `Payment Methods`, `Linked Accounts`, `Tour History`, `My Listings`, `Help Center`, and `Contact Us` must produce lightweight local visible behavior (dialog/sheet/snackbar or an already-existing referenced destination). Do not invent large unsupported screens or remote services.
- `Notifications` toggles local notification-preference state.
- `Dark Mode` toggles app theme state only if the existing theme architecture supports dark mode cleanly. If dark theme is not implemented in the current project, still provide visible local state/feedback rather than silently doing nothing; do not fabricate a half-broken global theme.
- `Language` opens a small local selector. The initial selected value is `English`. Do not invent localization infrastructure unless it already exists.
- `Sign Out` opens a confirmation dialog. Do not implement real authentication or clear unrelated app data unless an authentication system already exists.
- Tapping the small top-right avatar may remain on Profile or provide a small local account menu; it must not navigate to an invented account hierarchy.

#### Profile avatar asset rule

A dedicated local avatar asset named `user_profile` has now been supplied.

Rules:

- Use `R.drawable.user_profile` for the large Sarah Jenkins portrait inside the profile hero card.
- Reuse `R.drawable.user_profile` for the small circular avatar in the Profile top bar.
- Where other supplied screens show the same circular headshot treatment in the top bar, prefer reusing `user_profile` unless another real local avatar asset is explicitly present.
- Preserve the circular crop and clean portrait framing from the supplied Profile reference.
- Do not crop the Profile screenshot itself into a drawable resource.
- Do not replace `user_profile` with a downloaded portrait, generated image, or unrelated property image.

---

## 7. DATA AND STATE RULES

Keep all demo/reference data centralized and use stable IDs.

Recommended models may include:

### `Property`

- `id`
- `title`
- `priceDollars`
- `address`
- `shortLocation`
- `imageRes`
- `propertyType`
- `bedrooms`
- `bathrooms`
- `squareFeet`
- `rating`
- `badge`
- `isFeatured`
- `isSaved`
- `amenities`

Use integer/long dollar values for the reference prices instead of floating-point money.

### `PropertyFilterState`

- `query`
- `propertyType`
- `minPrice`
- `maxPrice`
- `bedrooms`
- `amenities`
- `sortMode`
- `isFilterPanelExpanded`

### `TourScheduleState`

- `propertyId`
- `selectedDateId`
- `selectedTimeId`
- `tourType`
- `availableDates`
- `availableTimes`

### `Amenity`

- `id`
- `label`
- `icon`

### `ReferenceUiScenario`

Use named reference states when screenshots intentionally show values that should not be recomputed on first render.

Examples:

- Search initial result label = `12 Properties Found`
- Search initial filter values = `$500,000` to `$2,500,000`, House, 3 bedrooms, Pool + Parking
- Schedule initial date/time = Oct 24 / 9:00 AM / In-Person
- Saved subtitle = `You have 4 curated properties saved.`
- Profile identity = Sarah Jenkins / Premium Member / Joined 2021
- Profile summary = 12 Saved Properties / 3 Tours Scheduled
- Profile preferences = Notifications ON / Dark Mode OFF / Language English

Profile-specific state may be modeled with a small immutable `ProfileUiState` containing the grounded identity, summary counts, notification toggle, dark-mode toggle, and language value. Keep the reference copy centralized instead of repeating it across Profile Composables.

Do not duplicate the same property independently in Home, Search, Saved, and Detail Composables.

Shared state expectations:

- Favorite changes should be reflected across Home/Search/Detail/Saved where the same property exists.
- Search/filter state should survive normal navigation when appropriate.
- Tour selections live in schedule state, not inside button-local variables scattered across Composables.

Important visible controls must never contain empty lambdas.

When a complete destination or backend is not supplied, prefer:

- local state change;
- Snackbar;
- `AlertDialog`;
- `ModalBottomSheet`;
- native Android share intent;

instead of:

- a no-op;
- a fake backend;
- fabricated remote data;
- invented phone/email/agent details;
- a large unreferenced screen.

---

## 8. RESPONSIVE COMPOSE LAYOUT

The supplied references are narrow mobile layouts, but the Android implementation must not hardcode screenshot width or height.

Never hardcode the full screenshot viewport.

Use Compose primitives such as:

- `fillMaxWidth()`
- `weight()`
- `aspectRatio()`
- `LazyColumn`
- `LazyRow`
- adaptive `Row` / `Column`
- `Arrangement.spacedBy()`
- `BoxWithConstraints` only when truly necessary
- `RangeSlider`/`Slider` when compatible with the project Material version

Use correct `WindowInsets` and account for system bars.

Requirements:

- match the compact-phone references closely;
- use `16.dp` as the default mobile horizontal margin from `DESIGN.md`;
- use `24.dp` as the default gap between major sections unless the screenshot clearly shows a tighter local grouping;
- no clipped text;
- no horizontal overflow;
- no stretched photography;
- major touch targets around 48dp minimum where practical;
- long Home/Search/Saved/Detail content must use lazy/scrollable containers;
- bottom navigation must not cover scrollable content;
- Property Detail bottom CTA area remains docked/fixed as shown;
- Schedule Tour Confirm Booking area remains docked/fixed as shown;
- Search filters must remain usable on shorter screens;
- Saved cards must keep the Schedule Tour button reachable;
- use horizontal scrolling for chip/date rows when needed;
- do not use giant fixed Spacer hacks to imitate screenshot height.

When font/display scaling changes, preserve hierarchy and function even if line breaks differ slightly.

---

## 9. REUSABLE COMPONENTS

Create reusable, stateless components where appropriate, for example:

- `RealtyTopBar`
- `RealtyBottomNavigation`
- `PropertySearchField`
- `PropertyTypeChip`
- `FeaturedPropertyCard`
- `RecommendedPropertyCard`
- `SearchResultPropertyCard`
- `SavedPropertyCard`
- `FavoriteButton`
- `PropertyBadge`
- `PropertyStatsRow`
- `PropertyStatCard`
- `AmenityCard`
- `FilterSection`
- `PriceRangeFilter`
- `BedroomSelector`
- `AmenitiesChecklist`
- `DateOptionCard`
- `TimeOptionButton`
- `TourTypeCard`
- `PrimaryNavyButton`
- `PropertySummaryCard`
- `ProfileIdentityCard`
- `ProfileStatCard`
- `ProfileSectionCard`
- `ProfileActionRow`
- `ProfilePreferenceRow`

Names may be adapted to existing project conventions.

Reusable components must not directly access ViewModels or `NavController`.

Use meaningful `contentDescription` values for important interactive icons/images and `null` only for genuinely decorative visuals.

Provide representative Compose previews where practical using centralized preview/reference data rather than copying screen strings into each preview.

---

## 10. ICONS AND MATERIAL TRANSLATION

Use Material Icons / Material Symbols Compose equivalents already available in the project when possible.

Do not add a web font or Google Fonts runtime dependency for icons.

If an exact icon is unavailable, choose the closest Material icon preserving the same meaning and visual weight.

Important icon meanings include:

- menu / hamburger
- search
- tune / filters
- home / explore
- favorite / saved
- person / profile
- arrow back
- share
- location pin
- bed
- bath / shower
- square footage / area
- pool
- gym / fitness
- parking
- WiFi
- calendar / tours
- image placeholder
- house / in-person tour
- video camera / video call
- chevron / pagination
- star / rating
- edit
- account / person
- payment card
- linked accounts / link
- history
- listing / real estate
- notifications / bell
- dark mode / moon
- language / globe
- help
- contact/support
- logout / sign out

Keep icon sizes and touch targets visually close to the screenshots rather than copying browser font-size values literally.

---

## 11. SCREEN-SPECIFIC INTERACTION RULES

### Favorite / Saved

- Maintain shared local saved state.
- Heart icons must visibly toggle.
- Saved screen should respond to unsaving.
- Do not implement account synchronization or cloud persistence unless already present.

### Search

- Search input updates local query state.
- Home search passes into Search when possible.
- Filters are local and deterministic.
- Reset restores reference values.
- Apply Filters visibly updates result state.
- Pagination controls visibly update page state even when additional reference data is unavailable.

### Schedule Tour

- Select date/time/type locally.
- Respect disabled time state.
- Confirm Booking shows a local confirmation summary.
- No remote reservation should be implied.

### Property Detail

- Back works.
- Share works through a native intent.
- Favorite works.
- Read More works.
- Schedule Tour works.
- Contact produces visible local behavior without invented contact details.

### Profile / menu / avatar

The dedicated User Profile screenshot is now supplied and is authoritative for Profile composition and copy.

- Implement Profile according to Section 6.6; do not replace Sarah Jenkins, Premium Member, Joined 2021, summary counts, settings rows, or initial preference states with invented alternatives.
- Do not invent a large navigation drawer or account system solely because hamburger/avatar controls appear on other screens.
- If a menu/avatar interaction is required outside Profile, use a small local sheet/menu with only destinations already present in the project.
- The Profile top bar itself shows the `Luxe Realty` wordmark at left and avatar at right with no visible hamburger icon; follow that screenshot rather than forcing the generic top-app-bar template.
- No real authentication, payment-account management, linked-account backend, notification service, localization engine, or listing-management backend is implied by the reference. Use local demo behavior when those rows are tapped unless such systems already exist.

### Intro

Intro remains deferred until its screenshot is supplied. Do not infer its implementation from `DESIGN.md` alone.

---

## 12. BUILD AND DELIVERY SAFETY

- Never leave TODOs.
- Never leave visible controls with no-op lambdas.
- Never leave unresolved imports.
- Never invent drawable names that do not exist.
- Never keep remote Stitch/Google-hosted reference image URLs in production UI code.
- Never truncate classes or Composables.
- Never comment out required behavior just to make the app compile.
- Prefer stable Material 3 APIs.
- Use `@OptIn` only when required.
- Avoid unnecessary third-party libraries.
- If the project uses a Gradle Version Catalog, add any required dependency through the catalog instead of hardcoding versions in module Gradle files.
- Preserve existing project conventions unless they conflict with these rules, `design.md`, or the supplied screenshots.
- Do not modify unrelated files during a focused screen task.

Before finishing:

1. Build the app.
2. Fix all compilation errors and unresolved imports.
3. Verify the Material 3 theme uses the exact `DESIGN.md` tokens: Primary `#1A237E`, Secondary `#303F9F`, Surface `#F8F9FA`, OnSurface `#1A1C1E`, SurfaceVariant `#E1E2EC`, OnSurfaceVariant `#44474E`, Outline `#74777F`, Error `#B3261E`.
4. Verify CTA buttons use Primary `#1A237E`.
5. Verify typography uses Inter when a real local Inter font exists, otherwise the supported sans-serif fallback, and that the declared 32/18/16/14/14/11sp type roles are represented in the theme.
6. Verify default mobile margin `16.dp`, major section spacing `24.dp`, card radius `16.dp`, button radius `12.dp`, input radius `8.dp`, and bottom-navigation top radius `24.dp` are implemented as shared tokens/defaults.
7. Verify property-card images use `16:9` and hero images use `4:3` where applicable without stretching.
8. Verify all 13 mapped local property image resources resolve.
9. Verify no remote reference-image dependency remains.
10. Verify Home visually matches `luxe_realty_dashboard.png`.
11. Verify The Beverly Modern Home card uses `the_beverly_modern`.
12. Verify The Beverly Modern Detail hero uses `the_beverly_modern2`.
13. Verify Home Featured, Recommended, Search, and Saved cards map to the correct local images.
14. Verify image aspect ratios are preserved and no property photo is stretched.
15. Verify Home search opens Search.
16. Verify Home filter button opens Search with filters visible.
17. Verify `View All` opens Search.
18. Verify The Beverly Modern opens Property Detail.
19. Verify Property Detail Back, Share, Favorite, Read More, Schedule Tour, and Contact all produce visible behavior.
20. Verify Property Detail has no bottom navigation.
21. Verify Schedule Tour preserves the placeholder property image treatment.
22. Verify Schedule Tour initial state is Oct 24, 9:00 AM, In-Person, with 5:00 PM disabled.
23. Verify Confirm Booking produces a local confirmation and does not imply a real backend reservation.
24. Verify Saved initial visible cards match Trousdale Estates, Park Avenue Penthouse, and Pacific Coast Hwy/Malibu reference data.
25. Verify Saved sort chips work locally.
26. Verify Saved Schedule Tour buttons open the schedule flow with the selected property's known title/location.
27. Verify Search initial filters match the reference state.
28. Verify Search page-1 cards use Azure Way, Skyline Blvd Apt 42B, Palm Drive Coral Gables, and Lofts Ave Unit 12 with the correct local images.
29. Verify Search Reset and Apply Filters work.
30. Verify Search favorite buttons update shared saved state.
31. Verify bottom-navigation active states and label variants match the supplied screen references.
32. Verify `R.drawable.user_profile` resolves correctly and is used for Sarah Jenkins / avatar treatments, and verify any still-missing map/logo visuals are not silently replaced with unrelated property photography or downloaded assets.
33. Verify Home/Search/Saved/Detail/Schedule/Profile use Material 3 `Scaffold` appropriately and docked bars do not overlap scrolling content.
34. Verify Search filter expand/collapse uses `animateContentSize()` and preserves the supplied initially-expanded state.
35. Verify Profile matches the supplied Sarah Jenkins reference: Premium Member, Joined 2021, exact bio, 12 Saved Properties, 3 Tours Scheduled, all four grouped sections, Sign Out, and Profile-active bottom navigation.
36. Verify Profile initial preference states are Notifications ON, Dark Mode OFF, Language English.
37. Verify Edit Profile, all Profile action rows, preference controls, Language, and Sign Out produce visible local behavior and do not contain no-op lambdas.
38. Verify the Profile top bar shows `Luxe Realty` at left and avatar at right without forcing a hamburger icon that is absent from the reference.
39. Verify the large Profile portrait and small Profile avatar use a real matching local avatar resource when one exists; otherwise use the neutral placeholder and report the missing asset.
40. Verify Intro has **not** been guessed or implemented from the one-line `DESIGN.md` description while its screenshot is still pending.
41. Compare every supplied screen against its mobile reference and correct obvious differences in spacing, typography emphasis, card radii, image crop, badge placement, bottom navigation, and docked actions.

The final implementation must be **compile-ready, responsive, native, reference-driven, and based on the user's actual local property assets rather than downloaded or guessed substitutes.**
