(ns y2026.day1
  (:require [clojure.string :as str]))

(def example "57\n57\n55\n57\n76\n78\n57\n45\n43\n78\n43\n76\n43\n78\n57\n45\n57\n76\n43\n43\n76")

(defn solve-p1 [input]
     (->> input
     str/split-lines
     (map Integer/parseInt)
     frequencies
     (sort-by last)
     (take-last 3)
     (map first)
     (reduce *)))

(solve-p1 example)
(solve-p1 (slurp "src/y2026/day1.txt"))