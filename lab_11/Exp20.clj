;; 
;; (println "===== EXPERIMENT 20 =====")
;; (println "JAVA INTEROPERABILITY IN CLOJURE")
;; 
;; ;; 1. JAVA STATIC METHODS
;; (println "\n--- JAVA STATIC METHODS ---")
;; 
;; (println "Absolute Value:" (Math/abs -50))
;; (println "Maximum Value:" (Math/max 25 40))
;; (println "Current Time in Milliseconds:" (System/currentTimeMillis))
;; 
;; 
;; ;; 2. CREATE JAVA OBJECTS
;; (println "\n--- JAVA OBJECT CREATION ---")
;; 
;; (def java-list (java.util.ArrayList.))
;; 
;; (.add java-list "Rohan")
;; (.add java-list "Aman")
;; (.add java-list "Rahul")
;; 
;; (println "Java ArrayList:" java-list)
;; (println "ArrayList Size:" (.size java-list))
;; (println "First Element:" (.get java-list 0))
;; 
;; 
;; ;; 3. JAVA HASHMAP AND INSTANCE METHODS
;; (println "\n--- JAVA HASHMAP ---")
;; 
;; (def java-map (java.util.HashMap.))
;; 
;; (.put java-map "Name" "Rohan")
;; (.put java-map "Course" "CSE")
;; (.put java-map "University" "KRMU")
;; 
;; (println "Java HashMap:" java-map)
;; (println "Name:" (.get java-map "Name"))
;; (println "Map Size:" (.size java-map))
;; 
;; 
;; ;; 4. CONVERT CLOJURE COLLECTION TO JAVA COLLECTION
;; (println "\n--- CLOJURE TO JAVA CONVERSION ---")
;; 
;; (def clojure-vector [10 20 30 40])
;; 
;; (def converted-list
;;   (java.util.ArrayList. clojure-vector))
;; 
;; (println "Original Clojure Vector:" clojure-vector)
;; (println "Converted Java ArrayList:" converted-list)
;; 
;; 
;; ;; 5. CONVERT JAVA COLLECTION TO CLOJURE
;; (println "\n--- JAVA TO CLOJURE CONVERSION ---")
;; 
;; (def converted-vector (vec java-list))
;; (def converted-map (into {} java-map))
;; 
;; (println "Java List to Clojure Vector:" converted-vector)
;; (println "Java Map to Clojure Map:" converted-map)
;; 
;; (println "\nExperiment 20 Completed Successfully!")
;; 