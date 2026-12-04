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

(defn combos [len]
  (map (partial apply str) (combo/selections [\r \g \b \o \v \y] len)))

(defn shortest-instr [code]
  (loop [i 1]
    (if (>= i (count code))
      (count code)
      (let [all-instrs-len (combos i)
            matches (filter (partial matches-code? code) all-instrs-len)
            instr (first matches)]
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

(solve "rgbrgbrgbr\n?rv\no??v???y\n??bg?v??\n??b?????\n???\n") ; 16
(solve (slurp "src/y2026/day4.txt"))