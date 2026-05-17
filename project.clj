(defproject fulala "0.1.0-SNAPSHOT"
  :description "Silent Luxury Chinese Bistro - Data-Oriented Management"
  :dependencies [[org.clojure/clojure "1.11.1"]
                 [com.taoensso/telemere "1.0.0-beta10"]] ; Modern logging/tracing
  :main ^:skip-aot fulala.core
  :target-path "target/%s"
  :profiles {:dev {:dependencies [[org.clojure/tools.namespace "1.3.0"]]
                   :source-paths ["dev"]}}
  :repl-options {:init-ns fulala.core})
