(ns y2019.day7
  (:require [y2019.intcode :as intcode]
            [clojure.math.combinatorics :as combo]))

(defn run-amps [init-state phases]
  (loop [output 0
         phases phases]
    (let [phase (first phases)
          phases (rest phases)
          state (intcode/bind-input init-state [phase output])
          exec (intcode/run-until intcode/halted? state)
          result (first (:output exec))]
      (if (empty? phases)
        result
        (recur result phases)))))

(defn run2 [f [pa pb pc pd pe]]
  (let [states (repeat 5 (intcode/read-state f))]
    (loop [ptr 0
           inputs [[pa 0] [pb] [pc] [pd] [pe]]]
      (let [ptr (mod ptr (count states))
            current (nth states ptr)
            current (intcode/bind-input current (nth inputs ptr))
            current (intcode/run-until intcode/input? current)
            output (first (:output current))]
        (if (not (intcode/halted? current))
          (let [next-ptr (mod (inc ptr) (count states))
                input (nth inputs next-ptr)
                input (conj input output)
                inputs (assoc inputs next-ptr input)]
            (recur (inc ptr) inputs))
          output)))))

;(run-amps (intcode/lit->state "3,31,3,32,1002,32,10,32,1001,31,-2,31,1007,31,0,33,1002,33,7,33,1,33,31,31,1,32,31,31,4,31,99,0,0,0") [1 0 4 3 2])
(defn solve [f]
  (let [state (intcode/read-state f)
        phases (combo/permutations [0 1 2 3 4])
        outputs (for [phase phases]
                  (run-amps state phase))
        max-output (apply max outputs)]
    max-output))

(defn solve2 [f]
  (let [phases (combo/permutations [5 6 7 8 9])
        outputs (for [phase phases]
                  (run2 f phase))
        max-output (apply max outputs)]
    max-output))

;(solve "src/y2019/d7.txt")
;(solve2 "src/y2019/d7e.txt")
(run2 "src/y2019/d7e.txt" [9 8 7 6 5])