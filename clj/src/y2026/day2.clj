(ns y2026.day2
  (:require [clojure.string :as str]))

(defn solve-p1 [prog]
  (loop [i 0
         c 0
         s (cycle "roygbv")]
    (if (>= i (count prog))
      c
      (let [current (nth prog i)]
        (if (= current (first s))
          (recur (inc i) (+ c 6) s)
          (if (= current (nth s 1))
            (recur (inc i) (inc c) (rest s))
            (recur i (inc c) (rest s))))))))

(defn dist [a b]
  (let [idxA (str/index-of "roygbv" a)
        idxB (str/index-of "roygbv" b)]
    (if (= idxA idxB)
      6
      (if (< idxA idxB)
        (- idxB idxA)
        (+ 6 (- idxB idxA))))))

(defn solve-p2 [prog]
  (let [s (cycle "roygbv")]
    (loop [offset 0
           prog prog]
      (if (empty? prog)
        offset
        (let [prog (sort-by (partial dist (nth s offset)) > prog)
              travel (dist (nth s offset) (first prog))]
          ;(println offset (take 6 (drop offset s)) " -> " (first prog) travel prog)
          (recur (+ offset travel) (rest prog)))))))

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