import SwiftUI

struct ContentView2: View {
    
    var firstName: String
    
    @State private var question = ""
    @State private var answer = ""
    @State private var imageURL = ""
    @State private var insult = ""
    
    var body: some View {
        ZStack {
            
            Color.black.ignoresSafeArea()
            
            VStack(spacing: 25) {
                
                Text("Your Digital Twin 🧬")
                    .foregroundColor(.green)
                    .font(.title2)
                
                // ✅ FIXED AVATAR (PNG instead of SVG)
                AsyncImage(url: URL(string: "https://api.dicebear.com/7.x/pixel-art/png?seed=\(firstName)")) { image in
                    image.resizable()
                } placeholder: {
                    ProgressView()
                }
                .frame(width: 150, height: 150)
                .clipShape(Circle())
                .shadow(color: .green, radius: 20)
                
                Text(firstName)
                    .foregroundColor(.white)
                    .font(.title)
                
                Divider().background(Color.green)
                
                // ✅ USER INPUT
                TextField("Type your question...", text: $question)
                    .padding()
                    .background(Color.white)
                    .cornerRadius(10)
                    .foregroundColor(.black)
                
                // ANSWER
                if !answer.isEmpty {
                    Text(answer.uppercased())
                        .font(.largeTitle)
                        .foregroundColor(.green)
                }
                
                // GIF
                if !imageURL.isEmpty {
                    AsyncImage(url: URL(string: imageURL))
                        .frame(width: 200, height: 200)
                }
                
                // BUTTON
                Button("ASK 😈") {
                    playGame()
                }
                .padding()
                .background(Color.green)
                .foregroundColor(.black)
                .cornerRadius(12)
                
                // ROAST
                if !insult.isEmpty {
                    Text(insult)
                        .foregroundColor(.red)
                        .padding()
                        .multilineTextAlignment(.center)
                }
                
                Spacer()
            }
            .padding()
        }
    }
    
    // MARK: - Game Logic
    
    func playGame() {
        guard !question.isEmpty else { return }
        
        answer = ""
        insult = ""
        
        fetchYesNo()
    }
    
    func fetchYesNo() {
        let url = URL(string: "https://yesno.wtf/api")!
        
        URLSession.shared.dataTask(with: url) { data, _, _ in
            if let data = data {
                let decoded = try? JSONDecoder().decode(YesNoResponse.self, from: data)
                
                DispatchQueue.main.async {
                    answer = decoded?.answer ?? ""
                    imageURL = decoded?.image ?? ""
                    
                    fetchInsult()
                }
            }
        }.resume()
    }
    
    func fetchInsult() {
        let url = URL(string: "https://evilinsult.com/generate_insult.php?lang=en&type=json")!
        
        URLSession.shared.dataTask(with: url) { data, _, _ in
            if let data = data {
                let decoded = try? JSONDecoder().decode(InsultResponse.self, from: data)
                
                DispatchQueue.main.async {
                    insult = decoded?.insult ?? ""
                }
            }
        }.resume()
    }
}

// MARK: - Models

struct YesNoResponse: Codable {
    let answer: String
    let image: String
}

struct InsultResponse: Codable {
    let insult: String
}

#Preview {
    ContentView2(firstName: "John")
}
