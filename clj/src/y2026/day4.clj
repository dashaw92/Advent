(ns y2026.day4
  (:require [clojure.string :as str]))

(defn print-code [len instr]
  (let [repetitions (inc (/ len (count instr)))
        full-output (repeat repetitions instr)
        joined (apply str full-output)
        truncated (apply str (take len joined))]
    truncated))

(defn char-matches? [n a b]
  (let [ca (nth a n)
        cb (nth b n)]
    (or (and (= \? ca) (not= \? cb)) (and (= \? cb) (not= \? ca)) (= ca cb))))

(defn matches-code? [code  instr]
  (let [printed (print-code (count code) instr)]
    (loop [i 0
           match? true]
      (if (or (not match?) (>= i (count code)))
        match?
        (recur (inc i) (and match? (char-matches? i code printed)))))))

(matches-code? "o??v???y" "ovyvo")