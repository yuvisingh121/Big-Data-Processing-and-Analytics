# BIG DATA AND ANALYTICS

PoliApps is a marketplace that is used to sell mobile apps. PoliApps manages millions of apps and is used by millions of users. PoliApps computes statistics about the usage of its apps and the characteristics of its users. The analyses are based on the following input data sets/files.

* **Apps.txt**
  * `Apps.txt` is a text file containing the list of mobile apps available on PoliApps. Each line of `Apps.txt` is associated with one app. PoliApps manages millions of apps.
  * Each line of `Apps.txt` has the following format:
    * `AppId,AppName,Price,Category,Company`
    where `AppId` is the unique identifier of the app while `AppName` is its name, `Price` is its price, `Category` is its category (`game`, `office`, `finance`, etc.), and `Company` is the company that developed the app.
  * For example, the following line:
    `App10,PolitoApp,0,Education,Polito`
    means that the app identified by the `AppId` `App10` is called `PolitoApp`, it costs 0 euros, it belongs to the `Education` category, and it is developed by `Polito`.

* **Users.txt**
  * `Users.txt` is a text file containing the profiles of the users of PoliApps. Each line is associated with one user. PoliApps has millions of users.
  * Each line of `Users.txt` has the following format:
    * `UserId,Name,Surname`
    where `UserId` is the unique identifier of the user while `Name` and `Surname` are his/her name and surname, respectively.
  * For example, the following line:
    `User15,Paolo,Garza`
    means that the name and surname of the user identified by the id `User15` are `Paolo` and `Garza`, respectively.

* **Actions.txt**
  * `Actions.txt` is a text file that is used to track downloads, installations, and removals of apps. A new line is appended at the end of `Actions.txt` every time a user downloads, installs, or removes an app. `Actions.txt` stores more than 20 years of data.
  * Each line of `Actions.txt` has the following format:
    * `UserId,AppId,Timestamp,Action`
    where `UserId` is the identifier of the user who performed the action specified in the field `Action` on the app with id `AppId` at time `Timestamp`. `Action` can assume one of the following three values: `"Download"`, `"Install"`, or `"Remove"`. Pay attention that the same user can perform the same action on the same app multiple times, in different timestamps. For instance, a user can install the same app multiple times. The field `Timestamp` is a string and its format is `"YYYY/MM/DD-HH:MM:SS"`.
  * For example, the following line:
    `User15,App10,2019/01/01-23:01:15,Install`
    means that `User15` installed (`Action` is equal to `Install`) the app `App10` on January 1, 2019, at 23:01:15.

---

## Exercise 1 – MapReduce and Hadoop (8 points)

### Exercise 1.1
The managers of PoliApps are interested in performing some analyses about their apps. Design a single application, based on MapReduce and Hadoop, and write the corresponding Java code, to address the following point:

1. **Companies with mainly free apps in the category Game.** The application considers only the apps of the category `Game` (`Category='Game'`) and selects the companies that developed a number of free apps greater than the number of non-free apps, considering only the category `Game`. An app is free if its price is equal to `0`. If the price of an app is greater than `0` then the app is non-free. Store the selected companies and the number of apps of the category `Game` developed by each of the selected companies in the output HDFS folder (one pair `(company, number of developed apps of the category Game)` per output line).

Suppose that the input is `Apps.txt` and has been already set. Suppose that also the name of the output folder has been already set.

* Write only the content of the Mapper and Reducer classes (`map` and `reduce` methods, `setup` and `cleanup` if needed). The content of the Driver must not be reported.
* Use the following two specific multiple-choice questions (Exercises 1.2 and 1.3) to specify the number of instances of the reducer class for each job.
* If your application is based on two jobs, specify which methods are associated with the first job and which are associated with the second job.
* If you need personalized classes, report for each of them:
  * the name of the class
  * attributes/fields of the class (data type and name)
  * personalized methods (if any), e.g., the content of the `toString()` method if you override it
  