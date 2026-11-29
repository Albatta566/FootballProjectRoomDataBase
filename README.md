# MyDataBaseRoom — إدارة اللاعبين والفرق (Android Room)

تطبيق أندرويد مبني بلغة **Java** باستخدام مكتبة **Room Database** لإدارة بيانات اللاعبين وربطهم بالمنتخبات/الفرق عبر علاقة مفتاح أجنبي (`Foreign Key`)، مع اعتماد معمارية `ViewModel` و `Repository` و `LiveData` و `ViewBinding`.

## أبرز المميزات
* **قاعدة بيانات Room مع علاقة Foreign Key:** ربط كيان `Player` بكيان `Team` عبر `teamId` مع فهرسة (`@Index`) لضمان سلامة البيانات وتنظيم العلاقة.
* **تعبئة افتراضية للفرق:** زراعة 5 فرق افتراضية تلقائياً عند إنشاء قاعدة البيانات لأول مرة (`الأرجنتين`، `البرازيل`، `فرنسا`، `إسبانيا`، `ألمانيا`).
* **إضافة وتعديل اللاعبين:** شاشات مخصصة لإضافة لاعب جديد (`AddPlayer`) وتعديل بيانات لاعب حالي (`EditPlayer`) مع اختيار الفريق من قائمة `Spinner` والتقاط صورة عبر الكاميرا.
* **معمارية نظيفة ومتفاعلة:** فصل منطق البيانات والعمليات الخلفية عبر `PlayerViewModel` و `PlayerReporiste` و `LiveData`.

## التقنيات والأدوات المستخدمة
* **Language:** Java
* **Database:** Android Room (`@Entity`, `@Dao`, `@ForeignKey`, `@TypeConverters`)
* **Architecture & UI:** `ViewModel`, `LiveData`, `ViewBinding`, `RecyclerView`, `Spinner`, `Material Components`
