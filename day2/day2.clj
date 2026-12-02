(require '[clojure.string :as str])

(def colors "roygbv")
(def rearr-program "")

(defn total-distance [program]
  (loop [pos 0
         [c & more] (seq program)
         total 0]
    (if-not c
      total
      (let [target (str/index-of colors c)
            m (mod (- target pos) 6)
            d (if (zero? m) 6 m)]
        (recur target more (+ total d))))))

(defn rearrange-colors [program]
  (let [order  [\r \v \b \g \y \o]
        frequ  (frequencies program)]
    (apply str
           (mapcat (fn [c] (repeat (get frequ c 0) c)) order))))

(assert (= 33  (total-distance (rearrange-colors "vrvbvg"))))
(assert (= 55  (total-distance (rearrange-colors "groovyyoyo"))))
(assert (= 103 (total-distance (rearrange-colors "roygbvroygbvroygbv"))))

(->> (slurp "input")
     (str/trim)
     (rearrange-colors)
     (total-distance)
     (println))
