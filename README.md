# TaskBoard
Application web de gestion de tâches (liste  à faire / en cours / terminées )
Auteur : Taher Tlili

## Fonctionnalités

- afficher les tâches regroupées par statut (TODO, DOING, DONE) 
- créer une tâche (nom, description, statut) 
- afficher le détail d'une tâche et la modifier  
- supprimer une tâche

Après chaque création, modification ou suppression, l'utilisateur est redirigé vers la page d'accueil. 
Les saisies sont validées (nom et description obligatoires, longueur limitée) et les erreurs s'affichent à côté du champ concerné. Une tâche inexistante affiche un message.

## Architecture (MVC avec Jakarta Faces)

- Modèle : Task, Task.Status et TaskRepository : Task représente une tâche. TaskRepository (bean CDI @ApplicationScoped) garde les tâches en mémoire : ajout avec identifiant, recherche par identifiant ou par statut, modification, suppression.
-  beans : TaskListBean, NewTaskBean et DetailTaskBean :  Ils fournissent les données aux vues et exécutent les actions des boutons, Ils utilisent TaskRepository par injection.
- Vues : tasks.xhtml, form.xhtml et details.xhtml : Ce sont des pages Facelets, sans logique métier.
- Fragments : WEB-INF/header.xhtml et WEB-INF/footer.xhtml : L'en-tête et le pied de page sont communs et inclus 

Correspondance vue / bean :

- tasks.xhtml : TaskListBean
- form.xhtml : NewTaskBean
- details.xhtml : DetailTaskBean (identifiant passé dans l'URL avec f:viewParam et f:viewAction)

Au démarrage, TaskRepository charge quelques tâches depuis WEB-INF/tasks.txt (une tâche par ligne : id,nom,description,statut). 
Les données sont en mémoire : elles sont perdues à l'arrêt ou au redéploiement de l'application.

## Structure du projet

    src/main/java/fr/urn/mastersime/taskboard/
        FacesActivator.java
        model/   Task.java, TaskRepository.java
        bean/    TaskListBean.java, NewTaskBean.java, DetailTaskBean.java
    src/main/webapp/
        tasks.xhtml, form.xhtml, details.xhtml
        resources/css/style.css
        WEB-INF/ header.xhtml, footer.xhtml, tasks.txt, beans.xml
    dist/taskboard.war