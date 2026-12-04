#include <stdio.h>
#include<stdlib.h>
#include<stdbool.h>
#pragma pack (1)
struct node {
    int data;
    struct node * lchild;
    struct node * rchild;
};
typedef struct node NODE;
typedef struct node * PNODE;
typedef struct node ** PPNODE;
// LDR
void Inorder (PNODE first){
    if(first!=NULL){
        Inorder(first->lchild);
        printf("%d\n",first->data);
        Inorder(first -> rchild);
    }
}

// DLR 

void Preorder (PNODE first){
    if(first!=NULL){
        printf("%d\n",first->data);
        Preorder(first->lchild);
        Preorder(first -> rchild);
    }
}

void Postorder (PNODE first){
    if(first!=NULL){
        Postorder(first->lchild);
        Postorder(first -> rchild);
        printf("%d\n",first->data);

    }
}
void Insert (PPNODE first, int ino){
    PNODE temp = NULL;

    PNODE newn  = NULL;
    newn = (PNODE) malloc (sizeof(NODE));
    newn -> data = ino;
    newn -> lchild = NULL;
    newn -> rchild = NULL;
    if(*first == NULL){
        *first = newn;
    }
    else{
        temp = *first;
        while (1){
            if(ino> temp -> data){
                if(temp -> rchild == NULL){
                    temp -> rchild = newn;
                    break;
                }
                temp = temp -> rchild; 
            }
            else if (ino< temp -> data){
                if(temp -> lchild ==NULL){
                    temp ->lchild = newn;
                    break;
                }
                temp = temp -> lchild;

            }
            else if (ino == temp -> data){
                printf("\nUnable to Inseert as Element is Duplicate\n");
                free(newn);
                return;
            }
        }

    }
}

int count (PNODE first){
    static int icount =0;
    if (first != NULL){
        icount++;

        count(first -> lchild);
        count(first -> rchild);
    }
    return icount;
}

bool search (PNODE first, int ino){
    bool bflag = false ;
    while (first != NULL){
        if(first -> data == ino){
            bflag = true;
            break;

        }
        else if (ino > first -> data ){
            first = first -> rchild;
        }
        else if (ino < first -> data){
            first = first -> lchild;
        }

    }

    return bflag;
}

int countleaf(PNODE first){
    static int icount = 0;
    if (first != NULL){
        if(first -> lchild == NULL && first -> rchild == NULL){
            icount++;
        }
        countleaf(first -> lchild);
        countleaf (first -> rchild);
    }
    return icount;
}

int countparent(PNODE first){
    static int icount = 0;
    if (first != NULL){
        if(first -> lchild != NULL || first -> rchild != NULL){
            icount++;
        }
        countparent(first -> lchild);
        countparent(first -> rchild);
    }
    return icount;
}



int main (){

    PNODE head = NULL;
    int iret =0;
    Insert(&head,11);
    Insert(&head,5);
    Insert(&head,17);
    Insert(&head,21);
    Insert(&head,4);
    Insert(&head,7);
    Insert(&head,15);


    printf("Inorder Display: \n");
    Inorder(head);

   

    iret =count(head);
    printf("Number of Nodes are: %d\n",iret);

    if(search(head,25)){
        printf("\n25 is Present is present id BST\n");
    }
    else {
        printf("\n25 is Present is not present id BST\n");
    }

    iret = countleaf(head);
    printf("\nNumber of leaf nodes are: %d\n",iret);

    iret = countparent(head);
    printf("\nNumber of parent nodes are: %d\n",iret);




    return 0;
}