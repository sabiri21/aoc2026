(require '[clojure.string :as str])

(defn parse-button [s]
  (cond
    (= s "oct")  #(parse-long (Long/toOctalString %)) ;; bind a function to every button, lowk tuff. really putting the function in functional programming today
    (= s "bksp") #(quot % 10)
    (str/starts-with? s "*") (let [a (parse-long (subs s 1))] #(* % a))
    (str/starts-with? s "/") (let [a (parse-long (subs s 1))] #(quot % a))
    (str/includes? s "->")   (let [[a b] (str/split s #"->")]
                               #(parse-long (str/replace (str %) a b)))
    :else (fn [v] (parse-long (str v s)))))

(defn parse-input [text]
  (map (comp parse-button second) (re-seq #"\[([^\]]+)\]" text)))

(defn reachable [n buttons]
  (reduce (fn [seen _]
            (into seen (for [v seen, f buttons
                             :let [val (f v)]  ;; works cause we bound a function to the button
                             :when (and val (<= val 9999))] 
                         val)))
          #{0}
          (range n)))

(->> (slurp "input")
     parse-input
     (reachable 100) ;; just hoping that a large enough n converges, no proof for whether this holds for any input also it's probably slow asl
     (reduce +)
     (println))
