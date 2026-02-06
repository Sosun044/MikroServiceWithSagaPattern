Microservice Transaction Management with Saga Pattern
Bu proje, mikroservis mimarilerinde dağıtık işlem yönetiminin (Distributed Transaction Management) Saga Pattern kullanılarak nasıl yönetildiğini somut bir şekilde göstermektedir. Geleneksel ACID işlemlerinin mikroservis dünyasındaki yetersizliğine çözüm olarak; asenkron haberleşme, gevşek bağlılık (loose coupling) ve nihai tutarlılık (eventual consistency) prensiplerini temel alır.


Architecture & Logic
Mikroservislerde her servisin kendi veritabanına sahip olması, servisler arası atomik işlemleri imkansız kılar. Bu proje, bu sorunu şu şekilde çözer:

Parçalı İşlemler: Büyük bir transaction, yönetilebilir yerel işlemlere bölünür.

Olay Odaklı Koordinasyon (Choreography): Servisler arası iletişim RabbitMQ üzerinden fırlatılan event'ler ile sağlanır.

Telafi Edici İşlemler (Compensating Actions): Herhangi bir adımda hata oluştuğunda, sistem önceki işlemleri geri alacak "telafi" event'lerini tetikleyerek veri bütünlüğünü korur.

Kategori,Teknoloji,Açıklama
Backend  = Java 21+ & Spring Boot,Modern mikroservis altyapısı.
Messaging = RabbitMQ,"Servisler arası asenkron, event-driven iletişim."
Database  = MongoDB,Esnek veri modelleme ve ölçeklenebilirlik.
DevOps  = Docker,"RabbitMQ ve MongoDB'nin izole, taşınabilir çalışması."

Neden MongoDB? E-ticaret sistemlerinde ürün katalogları genellikle esnek bir yapı gerektirir. 
Bu projede NoSQL kullanımı, mikroservislerin teknoloji bağımsızlığını (Polyglot Persistence) ve NoSQL ortamında Saga operasyonlarının nasıl yürütüldüğünü göstermek amacıyla tercih edilmiştir.



Workflow (Use Case Example)
Sistem üzerindeki bir akış şu şekilde işler:

Start: Ürün tabanlı bir işlem Saga sürecini başlatır.

Publish: İlgili servis işlemi tamamlar ve RabbitMQ üzerinden bir event yayınlar.

React: Diğer servisler bu event'i dinleyerek kendi yerel işlemlerini gerçekleştirir.

Rollback (Failure): Eğer bir adım başarısız olursa, bir "Failure Event" yayınlanır ve önceki tüm başarılı adımlar Compensating Action ile geri alınır.

Consistency: Sistem her durumda tutarlı bir nihai duruma ulaşır.

