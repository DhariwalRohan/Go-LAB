;; 
;; (println "===== EXPERIMENT 23 =====")
;; (println "EXCEPTION HANDLING AND ERROR MANAGEMENT")
;; 
;; ;; FUNCTION TO THROW CUSTOM EXCEPTION
;; (defn validate-age [age]
;;   (if (neg? age)
;;     (throw (ex-info
;;             "Age cannot be negative"
;;             {:age age :error-code 400}))
;;     (println "Valid Age:" age)))
;; 
;; 
;; ;; FUNCTION TO HANDLE DIFFERENT EXCEPTIONS
;; (defn run-test [test-name operation]
;;   (println "\n---" test-name "---")
;; 
;;   (try
;;     (operation)
;; 
;;     (catch ArithmeticException e
;;       (println "Arithmetic Exception:" (ex-message e)))
;; 
;;     (catch NullPointerException e
;;       (println "Null Pointer Exception:" (ex-message e)))
;; 
;;     (catch clojure.lang.ExceptionInfo e
;;       (println "Custom Exception:" (ex-message e))
;;       (println "Exception Data:" (ex-data e)))
;; 
;;     (finally
;;       (println "Finally Block Executed"))))
;; 
;; 
;; ;; 1. ARITHMETIC EXCEPTION
;; (run-test "ARITHMETIC EXCEPTION"
;;           (fn []
;;             (println "Result:" (quot 10 0))))
;; 
;; 
;; ;; 2. NULL POINTER EXCEPTION
;; (run-test "NULL POINTER EXCEPTION"
;;           (fn []
;;             (let [name nil]
;;               (println "Name Length:" (.length ^String name)))))
;; 
;; 
;; ;; 3. CUSTOM EXCEPTION
;; (run-test "CUSTOM EXCEPTION"
;;           (fn []
;;             (validate-age -5)))
;; 
;; 
;; ;; 4. SUCCESSFUL EXECUTION
;; (run-test "SUCCESSFUL EXECUTION"
;;           (fn []
;;             (validate-age 20)))
;; 
;; 
;; (println "\nExperiment 23 Completed Successfully!")
;; 