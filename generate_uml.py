import json
import uuid

def generate_id():
    # StarUML standard IDs are often alphanumeric; UUID is safe.
    return str(uuid.uuid4()).replace("-", "")[:24]

def create_mdj():
    project_id = generate_id()
    model_id = generate_id()
    
    # --- Elements ---
    # ACTORS
    customer_actor_id = generate_id()
    artist_actor_id = generate_id()
    admin_actor_id = generate_id()
    
    # USE CASES
    uc_gallery_id = generate_id()
    uc_bid_id = generate_id()
    uc_register_id = generate_id()
    uc_admin_id = generate_id()
    
    # CLASSES
    class_vm_id = generate_id()
    class_repo_id = generate_id()
    class_model_user_id = generate_id()
    class_model_art_id = generate_id()

    # MDJ Structure
    mdj = {
        "_type": "Project",
        "_id": project_id,
        "name": "ARTsFellow UML Project",
        "ownedElements": [
            {
                "_type": "UMLModel",
                "_id": model_id,
                "name": "ARTsFellow Architecture",
                "ownedElements": [
                    # --- USE CASE DIAGRAM ELEMENTS ---
                    {
                        "_type": "UMLUseCaseDiagram",
                        "_id": generate_id(),
                        "name": "Marketplace Use Cases",
                        "ownedViews": [] 
                    },
                    { "_type": "UMLActor", "_id": customer_actor_id, "name": "Customer" },
                    { "_type": "UMLActor", "_id": artist_actor_id, "name": "Artist" },
                    { "_type": "UMLActor", "_id": admin_actor_id, "name": "Administrator" },
                    { "_type": "UMLUseCase", "_id": uc_gallery_id, "name": "Browse Art Gallery" },
                    { "_type": "UMLUseCase", "_id": uc_bid_id, "name": "Place Real-time Bid" },
                    { "_type": "UMLUseCase", "_id": uc_register_id, "name": "Register as Professional Artist" },
                    { "_type": "UMLUseCase", "_id": uc_admin_id, "name": "Manage Platform Requests" },
                    
                    # --- CLASS DIAGRAM ELEMENTS ---
                    {
                        "_type": "UMLClassDiagram",
                        "_id": generate_id(),
                        "name": "Clean Architecture Classes"
                    },
                    {
                        "_type": "UMLClass",
                        "_id": class_vm_id,
                        "name": "AuthViewModel",
                        "operations": [
                            { "_type": "UMLOperation", "_id": generate_id(), "name": "signInWithEmail(email, pass)" },
                            { "_type": "UMLOperation", "_id": generate_id(), "name": "handleEmailLink(email, url)" }
                        ]
                    },
                    {
                        "_type": "UMLClass",
                        "_id": class_repo_id,
                        "name": "AuthRepositoryImpl",
                        "attributes": [
                            { "_type": "UMLAttribute", "_id": generate_id(), "name": "auth: FirebaseAuth" },
                            { "_type": "UMLAttribute", "_id": generate_id(), "name": "firestore: FirebaseFirestore" }
                        ]
                    },
                    {
                        "_type": "UMLClass",
                        "_id": class_model_user_id,
                        "name": "UserAccount",
                        "attributes": [
                            { "_type": "UMLAttribute", "_id": generate_id(), "name": "uid: String" },
                            { "_type": "UMLAttribute", "_id": generate_id(), "name": "role: UserRole" }
                        ]
                    },
                    
                    # --- SEQUENCE DIAGRAM (Interactions) ---
                    {
                        "_type": "UMLCollaboration",
                        "_id": generate_id(),
                        "name": "Bidding Interaction",
                        "ownedElements": [
                            {
                                "_type": "UMLInteraction",
                                "_id": generate_id(),
                                "name": "Place Bid Sequence",
                                "participants": [
                                    { "_type": "UMLLifeline", "_id": generate_id(), "name": "User", "represent": {"_ref": customer_actor_id} },
                                    { "_type": "UMLLifeline", "_id": generate_id(), "name": "DetailsScreen" },
                                    { "_type": "UMLLifeline", "_id": generate_id(), "name": "AuthViewModel", "represent": {"_ref": class_vm_id} }
                                ]
                            }
                        ]
                    }
                ]
            }
        ]
    }
    
    with open("ARTsFellow_UML.mdj", "w") as f:
        json.dump(mdj, f, indent=2)
    print("StarUML file generated: ARTsFellow_UML.mdj")

if __name__ == "__main__":
    create_mdj()
