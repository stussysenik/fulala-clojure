# SESSION.md - Silent Luxury Bistro Development Trace

## Context
- Project: `fulala-clojure`
- Philosophy: Data-Oriented Programming (DOP), REPL-first, Minimalist Luxury.
- Goal: System for managing a Chinese Bistro with dynamic daily rituals (Ginger Milk Curd).

## 2026-05-17: Initial Scaffolding
- Created `project.clj` with Leiningen defaults.
- Added `taoensso.telemere` for structured logging.
- Implemented `fulala.core` with initial menu data and atomic state.
- Created `dev/user.clj` for a smooth REPL development workflow.

## Data Model
- `initial-menu`: A vector of maps representing luxury dishes.
- `system-state`: An atom containing `:menu`, `:orders`, and `:daily-special`.

## Next Steps
- Implement "Ginger Milk Curd" ratio validation logic.
- Create seasonal menu transition functions.
- Design the template for A6 dessert inserts as data.
