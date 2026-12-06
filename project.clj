(defproject yukari-agent "0.1.0-SNAPSHOT"
  :description "FIXME: write description"
  :url "http://example.com/FIXME"
  :license {:name "Eclipse Public License"
            :url "http://www.eclipse.org/legal/epl-v10.html"}
  :dependencies [[org.clojure/clojure "1.12.8"]
                 [org.clojure/core.async "1.9.865"]
                 [environ "1.2.0"]
                 [com.stuartsierra/component "1.2.0"]
                 [slack-rtm "0.1.7"]
                 [ring "1.15.6"]
                 [ring/ring-json "0.5.1"]
                 [ring/ring-codec "1.3.0"]
                 [compojure "1.7.2"]
                 [cheshire "5.13.0"]
                 [clj-http "3.13.1"]
                 [org.clojure/data.xml "0.0.8"]
                 [org.clojure/tools.namespace "1.5.1"]]
  :profiles
  {:dev {:source-paths ["src" "dev"]}
   :uberjar {:main yukari-agent.system}})
