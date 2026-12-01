;; 
;; (println "===== EXPERIMENT 17 =====")
;; (println "CLOJURE CORE IMMUTABLE DATA STRUCTURES")
;; 
;; ;; 1. LIST
;; (println "\n--- LIST OPERATIONS ---")
;; 
;; (def my-list '(10 20 30))
;; 
;; (println "Original List:" my-list)
;; (println "First Element:" (first my-list))
;; (println "Rest of List:" (rest my-list))
;; 
;; (def new-list (conj my-list 5))
;; 
;; (println "New List after conj:" new-list)
;; (println "Original List unchanged:" my-list)
;; 
;; 
;; ;; 2. VECTOR
;; (println "\n--- VECTOR OPERATIONS ---")
;; 
;; (def my-vector [10 20 30])
;; 
;; (println "Original Vector:" my-vector)
;; (println "Element at index 1:" (get my-vector 1))
;; (println "Vector Count:" (count my-vector))
;; 
;; (def new-vector (conj my-vector 40))
;; 
;; (println "New Vector after conj:" new-vector)
;; (println "Original Vector unchanged:" my-vector)
;; 
;; 
;; ;; 3. MAP
;; (println "\n--- MAP OPERATIONS ---")
;; 
;; (def my-map {:name "Rohan" :age 20 :course "CSE"})
;; 
;; (println "Original Map:" my-map)
;; (println "Get Name:" (get my-map :name))
;; 
;; (def updated-map (assoc my-map :age 21))
;; (println "After assoc:" updated-map)
;; 
;; (def removed-map (dissoc updated-map :course))
;; (println "After dissoc:" removed-map)
;; 
;; (println "Original Map unchanged:" my-map)
;; 
;; 
;; ;; 4. SET
;; (println "\n--- SET OPERATIONS ---")
;; 
;; (def my-set #{10 20 30})
;; 
;; (println "Original Set:" my-set)
;; 
;; (def new-set (conj my-set 40))
;; (println "After conj:" new-set)
;; 
;; (def removed-set (disj new-set 20))
;; (println "After disj:" removed-set)
;; 
;; (println "Contains 10?" (contains? my-set 10))
;; (println "Original Set unchanged:" my-set)
;; 
;; (println "\nExperiment 17 Completed Successfully!")
;; 