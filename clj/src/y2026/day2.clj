(ns y2026.day2)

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

; Examples
(solve-p1 "roygbv")   ; 11
(solve-p1 "vbgyor")   ; 30
(solve-p1 "vvvvvv")   ; 35

; Part 1
(solve-p1 (slurp "src/y2026/day2.txt"))