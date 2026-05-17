(ns user
  (:require [clojure.tools.namespace.repl :refer [refresh]]
            [fulala.core :as core]))

(defn reset []
  (refresh)
  (println "System Reset. Luxury Restored."))

(comment
  ;; REPL workflow:
  (core/-main)
  
  ;; Inspect state
  @core/system-state
  
  ;; Simulate a table order
  (swap! core/system-state core/add-order (first core/initial-menu))
  )
