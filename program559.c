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
                break;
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
int main (){

    PNODE head = NULL;
    int iret =0;
    Insert(&head,11);
    Insert(&head,5);
    Insert(&head,17);

    printf("Inorder Display: \n");
    Inorder(head);

    printf("Preorder Display: \n");
    Preorder(head);

    printf("Postorder Display: \n");
    Postorder(head);

    iret =count(head);
    printf("Number of Nodes are: %d\n",iret);


    
    
    

    return 0;
}