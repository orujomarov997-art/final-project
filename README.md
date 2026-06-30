TaskMaster

TaskMaster არის Android აპლიკაცია დავალებების (Task) მართვისთვის — მომხმარებელს შეუძლია დაამატოს, ნახოს და წაშალოს თავისი დავალებები პრიორიტეტის მითითებით (მაღალი, საშუალო, დაბალი).

აპლიკაციის აღწერა

აპლიკაცია იხსნება ანიმირებული Splash ეკრანით (Lottie ანიმაცია), რომლის შემდეგაც მომხმარებელი გადადის მთავარ ეკრანზე, სადაც სიის სახით ნახულობს ყველა დავალებას. ქვედა მარჯვენა კუთხეში მდებარე FAB (Floating Action Button) ღილაკით იხსნება დიალოგი ახალი დავალების დასამატებლად — სათაური, აღწერა და პრიორიტეტი (Spinner-ით). თითოეულ დავალებას აქვს წაშლის ღილაკი, ასევე ზედა მენიუდან შესაძლებელია ყველა დავალების ერთდროულად წაშლა. სია ცარიელია — გამოჩნდება შესაბამისი შეტყობინება ცარიელ მდგომარეობაზე.

ფუნქციონალი


დავალების დამატება (სათაური, აღწერა, პრიორიტეტი)
დავალებების სია (RecyclerView)
ცალკეული დავალების წაშლა (დადასტურების დიალოგით)
ყველა დავალების ერთიანი წაშლა (მენიუდან)
მონაცემების შენახვა ლოკალურ ბაზაში (გადატვირთვის შემდეგაც არ იკარგება)
ანიმირებული Splash ეკრანი (Lottie) — ახალი ფუნქციონალი, რომელიც კურსზე არ გვისწავლია


ტექნიკური დეტალები

არქიტექტურა: MVVM (Model-View-ViewModel)


Model — Task (Room Entity)
DAO — TaskDao (მონაცემთა ბაზასთან მუშაობის ინტერფეისი)
Database — TaskDatabase (Room, Singleton პატერნი)
Repository — TaskRepository (შუალედური ფენა DAO-სა და ViewModel-ს შორის)
ViewModel — TaskViewModel (LiveData + Coroutines, ინახავს მონაცემებს ეკრანის როტაციისას)
View — MainActivity, SplashActivity (აკვირდება LiveData-ს, UI ავტომატურად განახლდება)


მონაცემთა ბაზა: Room (SQLite-ზე დაფუძნებული)

View Binding: გამოყენებულია ყველგან — findViewById() არსად გვხვდება

ახალი ფუნქციონალი: Lottie ანიმაცია (com.airbnb.android:lottie) Splash ეკრანზე

ენა: Kotlin

მინიმალური SDK: 24 | სამიზნე SDK: 35

გამოყენებული ბიბლიოთეკები

ბიბლიოთეკადანიშნულებაAndroidX Roomლოკალური მონაცემთა ბაზაAndroidX Lifecycle (ViewModel, LiveData)MVVM არქიტექტურის რეალიზაციაKotlin Coroutinesასინქრონული ოპერაციები ბაზასთანMaterial ComponentsUI კომპონენტები (Toolbar, FAB, TextInputLayout)Lottieანიმაცია Splash ეკრანზეViewBindingView-ებთან უსაფრთხო წვდომა

პროექტის სტრუქტურა

app/src/main/java/com/example/taskmaster/
├── data/
│   ├── model/        → Task.kt (Entity)
│   ├── dao/          → TaskDao.kt
│   ├── database/      → TaskDatabase.kt
│   └── repository/    → TaskRepository.kt
├── viewmodel/        → TaskViewModel.kt
└── ui/
    ├── MainActivity.kt
    ├── SplashActivity.kt
    └── adapter/        → TaskAdapter.kt

გაშვება


გახსენით პროექტი Android Studio-ში
დაელოდეთ Gradle Sync-ის დასრულებას
დააჭირეთ Run ღილაკს (▶) ემულატორზე ან რეალურ მოწყობილობაზე


ავტორი

ორუჯ — უნივერსიტეტის ფინალური გამოცდის პროექტი
