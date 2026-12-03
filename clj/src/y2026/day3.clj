(ns y2026.day3
  (:require [clojure.string :as str]))

(defn has-tree? [grid tree-pos] (not (nil? (some (partial = tree-pos) grid))))

(defn input->grid [input] (str/split-lines input))

(defn size
  "Return the size of the input grid as [width height]"
  [grid]
  [(count (first grid)) (count grid)])

(defn tree-coords [grid]
  (->> grid
       (map-indexed (fn [y line] (keep-indexed (fn [x item] (if (= \# item) [x y] nil)) line)))
       (apply concat)
       vec))

; For each tree, walk diagonally southeast (↘) until you find another tree (repeat this step for each point until outside of the grid, even if a tree is found).
; Manhattan distance from T₁ to T₂ is used to check for trees directly south (↓) and east (→) from T₁
; If trees are found at both checked points, it's a square
(defn find-squares [[treeX treeY] trees [width height]]
  (loop [d 1
         squares []]
    (if (or (>= (+ treeX d) width) (>= (+ treeY d) height))
      squares
      (let [tree-southeast? (has-tree? trees [(+ treeX d) (+ treeY d)])
            tree-south? (has-tree? trees [treeX (+ treeY d)])
            tree-east? (has-tree? trees [(+ treeX d) treeY])]
        (if (and tree-southeast? tree-south? tree-east?)
          (recur (inc d) (conj squares [[treeX treeY] [(+ treeX d) (+ treeY d)]]))
          (recur (inc d) squares))))))

(defn grid->squares [grid]
  (let [trees (tree-coords grid)]
    (loop [trees trees
           squares []]
      (if (empty? trees)
        squares
        (recur (rest trees) (concat squares (find-squares (first trees) trees (size grid))))))))


(grid->squares (input->grid "#####\n#####\n#####\n#####\n#####\n")) ;30
(grid->squares (input->grid (slurp "src/y2026/day3.txt")))
