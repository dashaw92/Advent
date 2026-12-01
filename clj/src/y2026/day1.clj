(ns y2026.day1
  (:require [clojure.string :as str]))

(def example "57\n57\n55\n57\n76\n78\n57\n45\n43\n78\n43\n76\n43\n78\n57\n45\n57\n76\n43\n43\n76")

(defn solve [input selector-fn]
     (->> input
     str/split-lines
     (map ^[String] Integer/parseInt)
     frequencies
     (sort-by last)
     (selector-fn 3)
     (map first)
     (reduce *)))

(def input (slurp "src/y2026/day1.txt"))

; Part 1
(solve example take-last)
(solve input take-last)

; Part 2
(solve example take)
(solve input take)