(ns scratch.scratch
  (:gen-class))

(defn greet
  "Callable entry point to the application."
  [data]
  (println (str "Hello, " (or (:name data) "World") "!")))

(defn -main
  "I don't do a whole lot ... yet."
  [& args]
  (greet {:name (first args)}))

(defn stuff
  (symbol? 'valid?)
  (symbol? "valid?")
  (symbol "valid?")
  (str 'valid?)

  (type 'valid?)
  (type :atoms)
  (type \A)
  (type "Stringy")
  (type 0x0420)
  (type (/ 1 3))

  (Integer/toBinaryString 0x0420)
  (rationalize 0.66)
  (rand)
  (inc (rand-int 6))
  (rand-nth [1 2 3 4 5 6 7 8 9])
  (rand-nth (seq #{:head :tails}))
  (java.util.UUID/randomUUID)
  (System/currentTimeMillis)
  (java.util.Date.)
;; (java.time.) ?? not sure how this works

  (name :atoms)
  (str :atoms)

  (symbol (name :atom))
  (symbol (str :atom))

  (defn fuzzy= [tolerance x y]
    (let [diff (Math/abs (- x y))]
      (< diff tolerance)))

  (fuzzy= 0.01 10 10.0000000000001)
  (fuzzy= 0.01 10 9.99999999999999)
  (fuzzy= 0.01 10 10.1)
  (fuzzy= 0.01 10 9.98)

  (list? (list 1 2 3))
  (seq? (list 1 2 3))
  (list? (cons 1 `(2 3)))
  (seq? (cons 1 `(2 3)))
  (type (cons 1 `(2 3)))
  (list? (range 3))
  (seq? (range 3))
  (type (range 3))
  (seq? (vec `(1 2 3)))
  (list? (vec `(1 2 3)))
  (type (vec `(1 2 3)))
  (type {:name "Alvin" :race :chipmunk})
  (seq? {:name "Simon" :race :chipmunk})
  (list? {:name "Theodore" :race :chipmunk})
  )
