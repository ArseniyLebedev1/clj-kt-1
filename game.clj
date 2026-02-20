(ns user)

(def lower-bound (atom 1))
(def upper-bound (atom 100))

(defn start
  "Start a new game with an inclusive range [n, m]."
  [n m]
  (let [low (min n m)
        high (max n m)]
    (reset! lower-bound low)
    (reset! upper-bound high)
    "Я готов..."))

(defn guess-my-number
  "Return the current guess (middle of the inclusive range)."
  []
  (quot (+ @lower-bound @upper-bound) 2))

(defn smaller
  "Indicate the secret number is smaller than the current guess."
  []
  (let [guess (guess-my-number)]
    (swap! upper-bound (constantly guess))
    (guess-my-number)))

(defn bigger
  "Indicate the secret number is bigger than the current guess."
  []
  (let [guess (guess-my-number)]
    (swap! lower-bound (constantly guess))
    (guess-my-number)))
