
// open System
// open Microsoft.Data.SqlClient

// // DATABASE CONNECTION
// let connectionString =
//     "Server=(localdb)\\MSSQLLocalDB;Database=StudentDB;Integrated Security=true;TrustServerCertificate=true;"

// // DOMAIN MODEL: STUDENT RECORD
// type Student = {
//     Id: int
//     Name: string
//     Marks: int
//     Department: string
// }

// // CREATE: ADD STUDENT
// let addStudentAsync (student: Student) = async {
//     use conn = new SqlConnection(connectionString)
//     do! conn.OpenAsync() |> Async.AwaitTask

//     let sql =
//         "INSERT INTO Students (Id, Name, Marks, Department) VALUES (@Id, @Name, @Marks, @Department)"

//     use cmd = new SqlCommand(sql, conn)

//     cmd.Parameters.AddWithValue("@Id", student.Id) |> ignore
//     cmd.Parameters.AddWithValue("@Name", student.Name) |> ignore
//     cmd.Parameters.AddWithValue("@Marks", student.Marks) |> ignore
//     cmd.Parameters.AddWithValue("@Department", student.Department) |> ignore

//     let! rows = cmd.ExecuteNonQueryAsync() |> Async.AwaitTask
//     printfn "Student added. Rows affected: %d" rows
// }

// // READ: GET ALL STUDENTS
// let getStudentsAsync() = async {
//     use conn = new SqlConnection(connectionString)
//     do! conn.OpenAsync() |> Async.AwaitTask

//     use cmd = new SqlCommand(
//         "SELECT Id, Name, Marks, Department FROM Students", conn)

//     let! sqlReader = cmd.ExecuteReaderAsync() |> Async.AwaitTask
//     use reader = sqlReader

//     let students = ResizeArray<Student>()
//     let mutable hasRow = true

//     while hasRow do
//         let! found = reader.ReadAsync() |> Async.AwaitTask
//         hasRow <- found

//         if found then
//             students.Add({
//                 Id = reader.GetInt32(0)
//                 Name = reader.GetString(1)
//                 Marks = reader.GetInt32(2)
//                 Department = reader.GetString(3)
//             })

//     return students |> Seq.toList
// }

// // UPDATE: CHANGE STUDENT MARKS
// let updateStudentAsync id newMarks = async {
//     use conn = new SqlConnection(connectionString)
//     do! conn.OpenAsync() |> Async.AwaitTask

//     use cmd = new SqlCommand(
//         "UPDATE Students SET Marks = @Marks WHERE Id = @Id", conn)

//     cmd.Parameters.AddWithValue("@Id", id) |> ignore
//     cmd.Parameters.AddWithValue("@Marks", newMarks) |> ignore

//     let! rows = cmd.ExecuteNonQueryAsync() |> Async.AwaitTask
//     printfn "Updated rows: %d" rows
// }

// // DELETE: REMOVE STUDENT
// let deleteStudentAsync id = async {
//     use conn = new SqlConnection(connectionString)
//     do! conn.OpenAsync() |> Async.AwaitTask

//     use cmd = new SqlCommand(
//         "DELETE FROM Students WHERE Id = @Id", conn)

//     cmd.Parameters.AddWithValue("@Id", id) |> ignore

//     let! rows = cmd.ExecuteNonQueryAsync() |> Async.AwaitTask
//     printfn "Deleted rows: %d" rows
// }

// // PATTERN MATCHING
// let getResult marks =
//     match marks with
//     | m when m >= 75 -> "Distinction"
//     | m when m >= 40 -> "Pass"
//     | _ -> "Fail"

// // HIGHER ORDER FUNCTION: FILTER PASSED STUDENTS
// let getPassedStudents students =
//     students |> List.filter (fun s -> s.Marks >= 40)

// // DISPLAY STUDENT RECORDS
// let displayStudents students =
//     students |> List.iter (fun s ->
//         printfn "ID: %d | Name: %s | Marks: %d | Department: %s | Result: %s"
//             s.Id s.Name s.Marks s.Department (getResult s.Marks)
//     )

// // MAIN ASYNCHRONOUS WORKFLOW
// let mainAsync = async {
//     try
//         printfn "===== STUDENT MANAGEMENT SYSTEM ====="

//         // READ
//         printfn "\n--- STUDENT RECORDS ---"
//         let! students = getStudentsAsync()
//         displayStudents students

//         // CREATE
//         printfn "\n--- ADD STUDENT ---"
//         let newStudent = {
//             Id = 4
//             Name = "Neha"
//             Marks = 90
//             Department = "CSE"
//         }
//         do! addStudentAsync newStudent

//         // UPDATE
//         printfn "\n--- UPDATE STUDENT ---"
//         do! updateStudentAsync 2 80

//         // DELETE
//         printfn "\n--- DELETE STUDENT ---"
//         do! deleteStudentAsync 3

//         // READ FINAL RECORDS
//         printfn "\n--- FINAL STUDENT RECORDS ---"
//         let! finalStudents = getStudentsAsync()
//         displayStudents finalStudents

//         // LIST OPERATIONS
//         printfn "\n--- PASSED STUDENTS ---"
//         let passed = getPassedStudents finalStudents
//         displayStudents passed

//         printfn "\nTotal Students: %d" (List.length finalStudents)
//         printfn "\nAssignment Completed Successfully!"

//     with ex ->
//         printfn "Error: %s" ex.Message
// }

// // ENTRY POINT
// [<EntryPoint>]
// let main argv =
//     Async.RunSynchronously mainAsync
//     0
