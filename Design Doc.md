# Design Doc

## API Design

| 操作 | API | 成功响应 |
| --- | --- | --- |
| 创建课程 | POST /api/courses | 201，返回课程 id、name |
| 学生选课 | PUT /api/students/{studentId}/courses/{courseId} | 204，无响应体 |
| 查询已选课程 | GET /api/students/{studentId}/courses | 200，返回课程列表 |
| 学生退课 | DELETE /api/students/{studentId}/courses/{courseId} | 204，无响应体 |

创建课程的请求体示例：`{"name":"Database"}`，id 由数据库生成。名称不能为空，最长 255 个字符；校验失败返回 400。选课相关接口中，学生或课程不存在时返回 404。

选课用 **PUT**，因为 URL 已指定学生和课程，要表达的是“让这条选课关系存在”。重复请求的结果相同，不会重复选课，这叫幂等。创建课程用 POST；退课用 DELETE，只移除关系，不删除课程。

## Database Design

一个学生可以选多门课，一门课也可以有多个学生，所以 Student 和 Course 是多对多关系。

| 表 | 字段 | 存什么 |
| --- | --- | --- |
| students | id、first_name、last_name、email_id | 学生信息 |
| courses | id、name | 课程信息 |
| student_courses | student_id、course_id | 哪个学生选了哪门课 |

`student_courses` 的两个字段分别指向学生和课程的 id，同一对学生和课程不能重复。

例如：

| student_id | course_id |
| --- | --- |
| 1 | 10 |
| 1 | 20 |
| 2 | 10 |

表示学生 1 选了课程 10、20，学生 2 也选了课程 10。退课时只删除对应的选课记录，学生和课程保留。

**Validation：**已确认数据库生成中间表及联合主键，并通过接口验证创建课程、选课、查询已选课程和退课。

