# 实用的Github项目

AI画图项目，对于软件工程这门课，有非常多的图需要绘制，有了这个工具，画图就方便多了，https://github.com/DayuanJiang/next-ai-draw-io?tab=readme-ov-file，下面的测试，让它画出OJ在线判题系统，不得不说，画的真好。

![image-20251209225052198](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20251209225052198.png)

可以将其部署在Docker中，只需要在Docker中运行：

```shell
docker run -d -p 3000:3000 \
  -e AI_PROVIDER=openai \
  -e AI_MODEL=gpt-4o \
  -e OPENAI_API_KEY=your_api_key \
  ghcr.io/dayuanjiang/next-ai-draw-io:latest
```

然后在浏览器中打开即可。访问 [http://localhost:3000](http://localhost:3000/)。

在测试让它画出系统功能图：

![image-20251209225425202](C:\Users\Lenovo\AppData\Roaming\Typora\typora-user-images\image-20251209225425202.png)