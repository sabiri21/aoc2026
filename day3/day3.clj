(require '[clojure.string :as str])

(defn parse-trees [lines]
  (set (for [[row line] (map-indexed vector lines)
             [col ch] (map-indexed vector line)
             :when (= ch \#)]
         [row col])))

(defn add [[r1 c1] [r2 c2]]
  [(+ r1 r2) (+ c1 c2)])

(defn count-squares [lines]
  (let [trees (parse-trees lines)
        n (max (count lines) (count (first lines)))]
    (count
     (for [p trees
           dr (range 1 n)
           dc (range 0 (- n dr))
           :let [v [dr dc]
                 perp [(- dc) dr]
                 p1 (add p v)
                 p2 (add p1 perp)
                 p3 (add p perp)]
           :when (and (contains? trees p1)
                      (contains? trees p2)
                      (contains? trees p3))]
       1))))

(assert (= 1   (count-squares [".#..." "....#" "....." "#...." "...#."])))
(assert (= 6   (count-squares ["..#...." "....#.." ".#....#" "...#..." "#....#." "..#...." "....#.."])))
(assert (= 5   (count-squares ["#.###" ".##.#" "##.##" ".#.#." ".##.#"])))
(assert (= 196 (count-squares (repeat 7 "#######"))))

(->> (slurp "input")
     str/split-lines
     (remove str/blank?)
     count-squares
     println)
