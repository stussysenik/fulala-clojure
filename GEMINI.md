# Project Instructions: Silent Luxury Chinese Bistro

## 1. Architectural Mandates
- **Pure DOP:** All domain logic must operate on immutable maps and vectors.
- **REPL-Driven:** Every function must be testable within the `user` namespace.
- **Minimalism:** Do not add libraries unless they provide essential structural value.

## 2. Domain Rituals
- **The Crash (Ginger Milk Curd):** Must maintain strict temperature (70-75°C) and ratio (1:10 ginger to milk).
- **Daily Rotation:** The `:daily-special` must be swappable without affecting core menu integrity.

## 3. Style Guidelines
- Use namespace aliases: `[fulala.core :as core]`.
- Prefer `defn` for logic and `def` for static data.
- Keep `src/fulala/core.clj` under 100 lines for as long as possible.
