(ns y2026.day4
  (:require [clojure.math.combinatorics :as combo]
            [clojure.string :as str]))

(defn print-code [len instr]
  (let [repetitions (inc (/ len (count instr)))
        full-output (repeat repetitions instr)
        joined (apply str full-output)
        truncated (apply str (take len joined))]
    truncated))

(defn char-matches? [n a b]
  (let [ca (nth a n)
        cb (nth b n)]
    (or (and (= \? ca) (not= \? cb))                        ; ca is a wildcard, cb must not be
        (and (= \? cb) (not= \? ca))                        ; cb is a wildcard, ca must not be
        (= ca cb))))                                        ; neither are wildcards, must be equal

(defn matches-code? [code instr]
  (let [printed (print-code (count code) instr)]
    (loop [i 0
           match? true]
      (if (or (not match?) (>= i (count code)))
        match?
        (recur (inc i) (and match? (char-matches? i code printed)))))))

(defn combos [items len]
  (map (partial apply str) (combo/selections items len)))

(defn requirements [code]
  (let [concrete (filter (partial not= \?) code)]
    (if (empty? concrete)
      [\r]
      concrete)))

(defn shortest-instr [code]
  (loop [i 1]
    (if (>= i (count code))
      (count code)
      (let [all-instrs-len (combos (requirements code) i)
            matches (filter (partial matches-code? code) all-instrs-len)
            instr (first matches)]
        (println i " " instr " " code)
        (if (not (nil? instr))
          ;(do
          ;  (println (str "Found " instr " for " code " (length " i ")"))
          ;  i)
          i
          (recur (inc i)))))))

(defn solve [input]
  (->> input
       str/split-lines
       (map shortest-instr)
       (reduce +)))

(defn remove-nl [input]
  (str/replace input "\n" ""))

; Part 1 (very slow already)
(solve "rgbrgbrgbr\n?rv\no??v???y\n??bg?v??\n??b?????\n???") ; 16
(solve (slurp "src/y2026/day4.txt"))

; Part 2 (is it just me or is it toasty in here?)
(solve (remove-nl "rro??\n?g\n?g???\n??r?????\n??g?\n??\nyy?v?o\n???v\nb?g??\n?y??v?or\n????r?o\n??\n?????\n?r??v?r")) ; 16