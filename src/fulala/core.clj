(ns fulala.core
  (:require [taoensso.telemere :as t]))

;; --- The Domain: Silent Luxury Dim Sum & Desserts ---
;; Represented as pure data (DOP). No classes, just maps and keywords.

(def schema
  {:item/id      :uuid
   :item/name    :string
   :item/price   :decimal
   :item/tags    #{:dim-sum :dessert :tea :seasonal}
   :item/status  #{:available :sold-out :coming-soon}})

(def initial-menu
  [{:item/id #uuid "550e8400-e29b-41d4-a716-446655440000"
    :item/name "Ginger Milk Curd (Jiangzhuang Nai)"
    :item/desc "Fresh old ginger juice crashed with 75°C dairy milk. Set table-side."
    :item/price 8.50
    :item/tags #{:dessert :ritual :daily}
    :item/ritual {:name "The Crash" :wait-min 5 :temp-c 75}}
   
   {:item/id #uuid "550e8400-e29b-41d4-a716-446655440001"
    :item/name "Har Gow"
    :item/desc "18-pleat crystal shrimp dumplings."
    :item/price 12.00
    :item/tags #{:dim-sum :classic}}])

;; --- State Management (Atomic & Minimal) ---
(defonce system-state (atom {:menu initial-menu
                             :orders []
                             :daily-special nil}))

;; --- Business Logic (Pure Functions) ---
(defn add-order [state order-item]
  (t/log! :info ["Adding order item" (:item/name order-item)])
  (update state :orders conj (assoc order-item :order/timestamp (java.util.Date.))))

(defn set-daily-special [state item]
  (t/log! :info ["Setting daily special" (:item/name item)])
  (assoc state :daily-special item))

;; --- Entry Point ---
(defn -main [& args]
  (t/log! :info "Bistro System Online. Silent Luxury Loading...")
  (println "Fulala Clojure REPL Ready."))
