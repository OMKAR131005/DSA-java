    import  java.util.ArrayList;
            public class permute {
                public static void main(String[] args) {
                  ArrayList<ArrayList<Integer>>ans=new ArrayList<>();
                  int []arr={1,2,3,4,5,6};
                  int[]track=new int[22];
                  ArrayList<Integer>temp=new ArrayList<>();
                  ArrayList<Integer>arrr=new ArrayList<>();
                  ArrayList<Boolean>visited=new ArrayList<>();
                  for (int i=0;i< arr.length;i++){
                      visited.add(false);
                  }
                    for (int i=0;i< arr.length;i++){
                        arrr.add(arr[i]);
                    }
                    for (int i=0;i< track.length;i++){
                        track[1]=0;
                    }
                  permute om=new permute();
            //      on.permute(ans,temp,visited,arr);
                    om.permute1(ans,arrr,0);
                    System.out.println(ans);

                }
                public void permute(ArrayList<ArrayList<Integer>>ans,ArrayList<Integer>temp, ArrayList<Boolean>visited,int []arr){
                    if(arr.length== temp.size()){
                        ans.add(new ArrayList<>(temp));
                        return;
                    }
                    for(int i=0;i<arr.length;i++){
                        if(!visited.get(i)){
                           visited.set(i,true);
                           temp.add(arr[i]);
                           permute(ans,temp,visited,arr);
                           temp.removeLast();
                           visited.set(i,false);

                        }
                    }
                }
                public void permute(ArrayList<ArrayList<Integer>>ans,ArrayList<Integer>arr,int index){
                    if(index==arr.size()){
                        ans.add(new ArrayList<>(arr));
                        return;
                    }

                    for(int i=index;i< arr.size();i++){
                        int a= arr.get(index);
                         arr.set(index,arr.get(i));
                         arr.set(i,a);
                         permute(ans,arr,index+1);
                         a= arr.get(index);
                         arr.set(index,arr.get(i));
                         arr.set(i,a);
                    }
                }
                public void permute1(ArrayList<ArrayList<Integer>>ans,ArrayList<Integer>arr,int index){
                    if(index==arr.size()){
                        ans.add(new ArrayList<>(arr));
                        return;
                    }
                    int[]track=new int[21];
                    for(int i=index;i< arr.size();i++){
                        if(track[10+arr.get(i)]==0) {
                            int a = arr.get(index);
                            arr.set(index, arr.get(i));
                            arr.set(i, a);
                            permute1(ans, arr, index + 1);
                            a = arr.get(index);
                            arr.set(index, arr.get(i));
                            arr.set(i, a);
                            track[10+arr.get(i)]=1;
                        }
                    }
                }
            }

