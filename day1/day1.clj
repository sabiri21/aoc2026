(require '[clojure.string :as str])

(defn product-by-frequency [n cmp]
  (->> (str/split-lines (slurp "input"))
       (remove str/blank?)
       (map parse-long)
       frequencies
       (sort-by val cmp)
       (take n)
       (map key)
       (apply *)))

(defn top-n-product    [n] (product-by-frequency n >))
(defn bottom-n-product [n] (product-by-frequency n <))

(println (top-n-product 3))
(println (bottom-n-product 3))
