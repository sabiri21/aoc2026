(require '[clojure.string :as str])

(defn valid-period? [line p]
  (->> (map-indexed vector line)
       (group-by (fn [[i _]] (mod i p)))
       vals
       (every? (fn [col]
                 (<= (count (disj (set (map second col)) \?)) 1)))))

(defn find-shortest-period [line]
  (->> (range 1 (inc (count line)))
       (filter #(valid-period? line %))
       first))

(assert (= (find-shortest-period "o??v???y") 5))
(assert (= (find-shortest-period "??bg?v??") 4))
(assert (= (find-shortest-period "??b?????") 1))

;; use ->> for part one
(-> (slurp "input")
     ;; (str/split-lines)
     (str/replace #"\R" "")
     ;; (map find-shortest-period)
     ;; (apply +)
     find-shortest-period
     println)
