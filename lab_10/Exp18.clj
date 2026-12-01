;; 
;; (println "===== EXPERIMENT 18 =====")
;; (println "SEQUENCE TRANSFORMATIONS")
;; 
;; ;; FIRST COLLECTION: VECTOR
;; (def numbers [1 2 3 4 5 6 7 8 9 10])
;; 
;; (println "\n--- VECTOR OPERATIONS ---")
;; 
;; (println "Original Vector:" numbers)
;; 
;; ;; MAP
;; (def squared (map #(* % %) numbers))
;; (println "Map - Squares:" squared)
;; 
;; ;; FILTER
;; (def even-numbers (filter even? numbers))
;; (println "Filter - Even Numbers:" even-numbers)
;; 
;; ;; REDUCE
;; (def total (reduce + numbers))
;; (println "Reduce - Sum:" total)
;; 
;; ;; TAKE
;; (println "Take First 5:" (take 5 numbers))
;; 
;; ;; DROP
;; (println "Drop First 5:" (drop 5 numbers))
;; 
;; ;; THREADING MACRO
;; (def result
;;   (->> numbers
;;        (filter even?)
;;        (map #(* % %))
;;        (take 3)))
;; 
;; (println "Threading Macro Result:" result)
;; 
;; 
;; ;; SECOND COLLECTION: LIST
;; (def marks '(45 80 35 90 60 25))
;; 
;; (println "\n--- LIST OPERATIONS ---")
;; 
;; (println "Original List:" marks)
;; 
;; ;; MAP
;; (println "Map - Add 5:" (map #(+ % 5) marks))
;; 
;; ;; FILTER
;; (println "Filter - Passed Marks:" (filter #(>= % 40) marks))
;; 
;; ;; REDUCE
;; (println "Reduce - Maximum Marks:" (reduce max marks))
;; 
;; ;; TAKE
;; (println "Take First 3:" (take 3 marks))
;; 
;; ;; DROP
;; (println "Drop First 2:" (drop 2 marks))
;; 
;; ;; THREADING MACRO
;; (def passed-marks
;;   (->> marks
;;        (filter #(>= % 40))
;;        (map #(+ % 5))
;;        (take 3)))
;; 
;; (println "Threading Macro Result:" passed-marks)
;; 
;; (println "\nExperiment 18 Completed Successfully!")
;; 