(ns y2026.day2
  (:require [clojure.string :as str]))

(defn dist [a b]
  (let [idxA (str/index-of "roygbv" a)
        idxB (str/index-of "roygbv" b)]
    (if (< idxA idxB)
        (- idxB idxA)
        (+ 6 (- idxB idxA)))))

(defn solve-p1 [prog]
  (->> prog
       (str \r)
       (partition 2 1 prog)
       drop-last
       (map (fn [[a b]] (dist a b)))
       (reduce +)))

(defn solve-p2 [prog]
  (solve-p1 (apply str (sort-by (partial dist \r) > prog))))

;;; Part 1
; Examples
(solve-p1 "roygbv")                                         ; 11
(solve-p1 "vbgyor")                                         ; 30
(solve-p1 "vvvvvv")                                         ; 35
; Solution
(solve-p1 (slurp "src/y2026/day2.txt"))

;;; Part 2
; Examples
(solve-p2 "rybryb")                                         ;32
(solve-p2 "vrvbvg")                                         ;33
(solve-p2 "groovyyoyo")                                     ;55
(solve-p2 "roygbvroygbvroygbv")                             ;103
; Solution
(solve-p2 (slurp "src/y2026/day2.txt"))
